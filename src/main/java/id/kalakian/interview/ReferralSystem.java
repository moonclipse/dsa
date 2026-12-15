package id.kalakian.interview;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ReferralSystem {
  static List<User> users = new ArrayList<>();

  static void createUser(String userId) {
    users.add(new User(userId));
  }

  static void createUser(String userId, String referrerUserId) {
    User user = new User(userId);
    users.add(user);
    User referredUser = findUserBy(referrerUserId);
    referredUser.addReferral(user);
  }

  static int calculateBonus(String userId) {
    User user = findUserBy(userId);

    int bonus = 0;
    int currentCount = 0;
    Level currentLevel = Level.ZERO;
    int currentLevelSize = user.referredUsersCount();

    Queue<User> userQueue = new LinkedList<>();
    userQueue.addAll(user.referredUsers());

    while (!userQueue.isEmpty()) {
      User currentUser = userQueue.poll();
      userQueue.addAll(currentUser.referredUsers());

      bonus += currentLevel.bonus();

      if (currentCount == currentLevelSize - 1) {
        currentCount = 0;
        currentLevel = currentLevel.increase();
        currentLevelSize = userQueue.size();
      } else {
        currentCount++;
      }
    }

    return bonus;
  }

  enum Level {
    ZERO {
      @Override
      int bonus() {
        return 5;
      }

      @Override
      Level increase() {
        return Level.ONE;
      }
    },
    ONE {
      @Override
      int bonus() {
        return 3;
      }

      @Override
      Level increase() {
        return Level.DEFAULT;
      }
    },
    DEFAULT {
      @Override
      int bonus() {
        return 0;
      }

      @Override
      Level increase() {
        return DEFAULT;
      }
    };

    abstract int bonus();

    abstract Level increase();
  }

  static User findUserBy(String userId) {
    return users.stream().filter(user -> user.isId(userId)).findFirst().get();
  }

  static class User {
    String userId;
    List<User> referredUsers = new ArrayList<>();

    User(String userId) {
      this.userId = userId;
    }

    void addReferral(User user) {
      referredUsers.add(user);
    }

    boolean isId(String userId) {
      return this.userId.equals(userId);
    }

    Collection<User> referredUsers() {
      return referredUsers;
    }

    int referredUsersCount() {
      return referredUsers.size();
    }
  }

  public static void main(String[] args) {
    createUser("john"); // without referrer

    createUser("jim", "john");

    createUser("bob", "jim");

    createUser("alex", "john");

    createUser("adam", "alex");

    createUser("alice", "alex");

    int johnBonus = calculateBonus("john"); // 5 + 5 + 3 + 3 + 3 = 19$
    System.out.println("johnBonus=" + johnBonus);

    int jimBonus = calculateBonus("jim"); // 5$
    System.out.println("jimBonus=" + jimBonus);

    int alexBonus = calculateBonus("alex"); // 5 + 5 = 10$
    System.out.println("alexBonus=" + alexBonus);
  }
}
