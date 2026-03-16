package com.netflix.main;

import java.util.Scanner;
import com.netflix.service.NetflixService;

public class NetflixApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        NetflixService service = new NetflixService();

        while (true) {

            String command = sc.next();

            switch (command) {

                case "ADD_CONTENT":
                    String type = sc.next();
                    String title = sc.next();
                    double rating = sc.nextDouble();
                    service.addContent(type, title, rating);
                    break;

                case "WATCH":
                    String titleWatch = sc.next();
                    service.watchContent(titleWatch);
                    break;

                case "RECENTLY_WATCHED":
                    service.showRecentlyWatched();
                    break;

                case "RECOMMEND":
                    int n = sc.nextInt();
                    service.recommend(n);
                    break;

                case "EXIT":
                    return;
            }
        }
    }
}