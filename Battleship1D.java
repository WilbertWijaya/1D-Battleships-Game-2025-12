import java.util.Scanner;
import java.util.Random;

public class Test01 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Random ran = new Random();

    System.out.println("BATTLESHIP GAME START!!!");
    int N, M;

    while (true) {
      System.out.println("Set the size of the field cadet");
      N = Integer.parseInt(sc.nextLine());
      System.out.println("Set the number of battleships cadet");
      M = Integer.parseInt(sc.nextLine());
      if (N <= 0 || M <= 0) {
        System.out.println("Please enter a positive number cadet");
        System.out.println("");
      } else if (N < M) {
        System.out.println("BATTLESHIP NUMBER IS GREATER THAN FIELD SIZE, PLEASE RE-ENTER");
        System.out.println("");
      } else {
        break;
      }
    }

    char[] playerField = setPlayerField(sc, N, M);
    char[] cpuField = setCpuField(ran, N, M);

    System.out.println("ENEMY HAS SET THEIR BATTLESHIP FIELD");
    System.out.println();
    System.out.println("[GAME START] FIRST TURN IS CADET");
    System.out.println();

    while (true) {
      System.out.println("---CADET'S TURN---");
      displayCpuField(cpuField, N);
      int pAttIndex = playerAttIndex(sc, N);
      playerAttacking(cpuField, pAttIndex);
      int x = pFinish(cpuField, N);
      if (x == 0) {
        System.out.println("[GAME OVER] CADET WINS");
        System.out.println();
        break;
      }

      System.out.println("---ENEMY'S TURN---");
      cpuAttacking(ran, playerField, N);
      int y = cFinish(playerField, N);
      if (y == 0) {
        System.out.println("[GAME OVER] ENEMY WINS");
        System.out.println();
        break;
      }

    }

    System.out.print("[CADET'S FIELD]");
    for (char c : playerField) {
      System.out.print(c);
    }
    System.out.println();

    System.out.print("[ENEMY'S FIELD]");
    for (char x : cpuField) {
      System.out.print(x);
    }
    System.out.println();
  }

  static char[] setPlayerField(Scanner sc, int N, int M) {
    while (true) {
      System.out.println("CADET, PLEASE SET YOUR BATTLESHIP FIELD(B FOR BATTLESHIP, = FOR EMPTY)");
      int count = 0;
      String haichi = sc.nextLine();
      char[] array = haichi.toCharArray();
      if (array.length != N) {
        System.out.println("CADET, PLEASE ENTER A FIELD OF SIZE " + N);
        System.out.println("");
        continue;
      }

      boolean inval = false;
      for (char a : array) {
        switch (a) {
          case 'B':
            count++;
            break;
          case '=':
            break;
          default:
            System.out.println("CADET, PLEASE ENTER ONLY 'B' OR '='");
            System.out.println();
            inval = true;
            break;
        }
      }
      if (inval == true) {
        continue;
      } else if (count != M) {
        System.out.println("CADET, PLEASE PLACE EXACTLY " + M + " BATTLESHIPS");
        System.out.println("");
      } else {
        return array;
      }
    }
  }

  static char[] setCpuField(Random ran, int N, int M) {
    char[] cpuField = new char[N];

    for (int i = 0; i < N; i++) {
      cpuField[i] = '=';
    }
    for (int j = 0; j < M; j++) {
      int sig = ran.nextInt(N);
      if (cpuField[sig] == '=') {
        cpuField[sig] = 'B';
      } else {
        j--;
      }
    }
    return cpuField;
  }

  static void displayPlayerField(char[] playerField, int N) {
    for (int i = 0; i < N; i++) {
      System.out.print(playerField[i]);
    }
    System.out.println();
  }

  static void displayCpuField(char[] cpuField, int N) {
    System.out.print("[ENEMY'S FIELD]");
    for (int i = 0; i < N; i++) {
      if (cpuField[i] == 'X') {
        System.out.print("X");
      } else if (cpuField[i] == 'x') {
        System.out.print('x');
      } else {
        System.out.print('?');
      }
    }
    System.out.println();
  }

  static int playerAttIndex(Scanner sc, int N) {
    while (true) {
      System.out.println("CADET, PLEASE ENTER THE INDEX OF THE ENEMY'S FIELD TO ATTACK (0-" + (N - 1) + ")");
      int att = Integer.parseInt(sc.nextLine());
      if (att < 0 || att >= N) {
        System.out.println("CADET, PLEASE ENTER A VALID INDEX BETWEEN 0 AND " + (N - 1));
        System.out.println();
      } else {
        return att;
      }

    }
  }

  static void playerAttacking(char[] cpuField, int pAttIndex) {
    if (cpuField[pAttIndex] == 'B') {
      System.out.println("[CADET'S ATTACK RESULT] HIT! ENEMY BATTLESHIP DESTROYED");
      System.out.println();
      cpuField[pAttIndex] = 'X';
    } else if (cpuField[pAttIndex] == '=') {
      System.out.println("[CADET'S ATTACK RESULT] MISS");
      System.out.println();
      cpuField[pAttIndex] = 'x';
    } else {
      System.out.println("CADET, YOU MISSED!");
      System.out.println();
    }
  }

  static void cpuAttacking(Random ran, char[] playerField, int N) {
    int cpuAttIndex;
    while (true) {
      cpuAttIndex = ran.nextInt(N);
      if (playerField[cpuAttIndex] != 'B' && playerField[cpuAttIndex] != '=') {
        continue;
      } else {
        break;
      }
    }
    System.out.println("ENEMY ATTACKS " + cpuAttIndex);
    if (playerField[cpuAttIndex] == 'B') {
      System.out.println("[ENEMY'S ATTACK RESULT] HIT! CADET'S BATTLESHIP DESTROYED");
      playerField[cpuAttIndex] = 'X';
    } else if (playerField[cpuAttIndex] == '=') {
      System.out.println("[ENEMY'S ATTACK RESULT] MISS");
      playerField[cpuAttIndex] = 'x';
    }
    System.out.print("CADET'S FIELD:");
    displayPlayerField(playerField, N);
    System.out.println();
  }

  static int pFinish(char[] cpuField, int N) {
    int flag = 0;
    for (int i = 0; i < N; i++) {
      if (cpuField[i] == 'B') {
        flag = 1;
      }
    }
    return flag;
  }

  static int cFinish(char[] playerField, int N) {
    int flag = 0;
    for (int i = 0; i < N; i++) {
      if (playerField[i] == 'B') {
        flag = 1;
      }
    }
    return flag;
  }
}
