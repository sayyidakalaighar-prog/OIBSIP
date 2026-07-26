


import java.util.Scanner;
import java.util.Random;
import java.lang.Math;
import java.util.InputMismatchException;
class NumberGuessGame{
    

    int count = 0, round = 0;
    boolean guessed_correct;
    double score = 0, avg_score;
    static String gamer_name;
    int totalScore;
    

    static Random random = new Random();
    static Scanner input = new Scanner(System.in);

    public double start_game(int max_attempts, int generated_num, int limit) {
        count = 0;
        this.round++;
        int guess_num;
        System.out.println("\n"+this.gamer_name+", You have "+max_attempts+" attempts to guess the number from 1 to "+limit);
        
        while(count < max_attempts){
            System.out.println("\nAttempt "+(this.count+1)+" of "+max_attempts);
            try{
            System.out.print("Enter a guess : ");
            guess_num = input.nextInt();
            if(guess_num <= 0 || guess_num >limit ){
                System.out.println("\nPlease guess from 1 to "+limit);
                continue;
            }
            guessed_correct = checkNum_Status(guess_num, generated_num, max_attempts);
            if(guessed_correct){
                this.score = (((double)max_attempts - count)/max_attempts)*100.0;
                this.totalScore += this.score;
                System.out.println("Round "+this.round+" guessed in "+(this.count+1)+" attempts with score : "+Math.round(this.score));
                return score;
            }
            }
            catch(InputMismatchException e){
            System.out.println(e+", Please enter valid input.\nINPUT MUST BE A NUMBER. ");
            input.nextLine();
            }
            count++;
        }
        return score;
    }


    public boolean checkNum_Status(int num, int generated_num, int max_attempts){
        if(num == generated_num){
            System.out.println("\nCorrect !");
            return true;
        } else if(num > generated_num){
            System.out.println("\nToo High !");
            check_lost(max_attempts, generated_num);
        }
        else{
            System.out.println("\nToo Low !");
            check_lost(max_attempts, generated_num);
        }
        return false;
    }

    public void check_lost(int max_attempts, int generated_num){
        if(this.count == max_attempts - 1){
            System.out.println("\nYou Lost ! The number was "+generated_num);
        }
    }


    public void ask_gameLevel(){
        System.out.println("\nNumber guessing game has three levels ");
        System.out.println("1.Easy (1 -50 , 10 attempts) \n2.Medium (1 - 100, 7 attempts) \n3.Hard (1 - 200, 5 attempts)\n");
        System.out.print(this.gamer_name+", choose your game level by clicking (1 or 2 or 3) : ");
        int inputLevel = input.nextInt();
        switch(inputLevel){
            case 1:
                easyLevelGame();
                break;
                case 2:
                    mediumLevelGame();
                    break;
                    case 3:
                        hardLevelGame();
                        break;
                        default:
                            System.out.println("\nInvalid Level. ");
        }
    }

    public void easyLevelGame(){
        int generated_num = random.nextInt(50) + 1;
        this.score = start_game(10, generated_num, 50);
        if(round > 1){
        this.avg_score = this.totalScore / round;
        System.out.println("Total rounds Score : "+Math.round(avg_score));
        }
    }

    public void mediumLevelGame(){
        int generated_num = random.nextInt(100) + 1;
        this.score = start_game(7, generated_num, 100);
        if(round > 1){
        this.avg_score = this.totalScore / round;
        System.out.println("Total rounds Score : "+Math.round(avg_score));
        }
    }

    public void hardLevelGame(){
        int generated_num = random.nextInt(200) + 1;
        this.score = start_game(5, generated_num, 200);
        if(round > 1){
        this.avg_score = this.totalScore / round;
        System.out.println("Total rounds Score : "+Math.round(avg_score));
        }
    }

    
    public static void main(String[] args){
        System.out.println("\nWelcome to Number Guessing game. \n");
        System.out.print("Enter your gaming name to track progress : ");
        gamer_name = input.nextLine();
        NumberGuessGame user = new NumberGuessGame();
        user.ask_gameLevel();
        boolean playAgain = true;
        while(playAgain){
        System.out.print("\nHey, "+user.gamer_name+" Do you want to play again (yes or no) ? ");
        String response = input.next();
        if(!response.equals("yes")){
            playAgain = false;
            System.out.println("\nOk ! "+gamer_name+", Enjoy your day. \n");
        } else{
            System.out.println("\nHurrah...");
            user.ask_gameLevel();
        }
        }

    }
    }


