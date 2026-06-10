import java.util.Timer;
import java.util.TimerTask;


public class Game {
    public int cookieCounter;
    public int cookiesPerClick;
    private int cookiesPerSecond;

    public int doubleCookiesCost;
    public int upgrade1Cost;
    public int upgrade2Cost;
    public int upgrade3Cost;


    public Game() {
        this.cookieCounter = 0;
        this.cookiesPerClick = 1;
        this.cookiesPerSecond = 0;
        this.upgrade1Cost = 5;
        this.upgrade2Cost = 25;
        this.upgrade3Cost = 50;

        doubleCookiesCost = 100;


        Timer  timer = new Timer();
        TimerTask slow = new TimerTask() {
            @Override
            public void run() {
                slowCookie();
            }
        };
        timer.schedule(slow, 0, 1000);


    }




    public void click() {
        cookieCounter+=cookiesPerClick;
    }


    public void buyUpgrade1() {
        if(cookieCounter > upgrade1Cost ) {
            cookieCounter -= upgrade1Cost;
            cookiesPerClick++;
            upgrade1Cost += cookiesPerClick;
        }
    }


    public void buyUpgrade2() {
        if(cookieCounter > upgrade2Cost ) {
            cookieCounter -= upgrade2Cost;
            cookiesPerSecond++;
            upgrade2Cost += cookiesPerSecond;
        }
    }


    public void buyUpgrade3() {
        if(cookieCounter > upgrade3Cost ) {
            cookieCounter -= upgrade3Cost;
            cookiesPerSecond += 15;
            upgrade3Cost += 50;
        }
    }

    public void slowCookie() {
        cookieCounter+=cookiesPerSecond;
    }
}

