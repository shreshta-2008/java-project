package com.netflix.service;

import com.netflix.model.Content;

public class NetflixService {

    private Content[] catalog = new Content[100];
    private int size = 0;

    private Content[] history = new Content[100];
    private int top = -1;

    // ADD CONTENT
    public void addContent(String type, String title, double rating) {

        Content c = new Content(type, title, rating);
        catalog[size++] = c;

        mergeSortByTitle(0, size - 1);

        System.out.println("Content added successfully");
    }

    // WATCH CONTENT
    public void watchContent(String title) {

        int index = binarySearch(title);

        if (index != -1) {
            history[++top] = catalog[index];
            System.out.println("Now Watching: " + catalog[index].getTitle());
        } else {
            System.out.println("Content not found");
        }
    }

    // RECENTLY WATCHED
    public void showRecentlyWatched() {

        System.out.println("Recently Watched:");

        for (int i = top; i >= 0; i--) {
            System.out.println(history[i].getTitle());
        }
    }

    // RECOMMEND CONTENT
    public void recommend(int n) {

        Content[] temp = new Content[size];

        for (int i = 0; i < size; i++) {
            temp[i] = catalog[i];
        }

        mergeSortByRating(temp, 0, size - 1);

        System.out.println("Recommended Content:");

        for (int i = 0; i < n && i < size; i++) {
            System.out.println(temp[i]);
        }
    }

    // BINARY SEARCH
    private int binarySearch(String title) {

        int left = 0;
        int right = size - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            int compare = catalog[mid].getTitle().compareToIgnoreCase(title);

            if (compare == 0)
                return mid;

            if (compare < 0)
                left = mid + 1;
            else
                right = mid - 1;
        }

        return -1;
    }

    // MERGE SORT BY TITLE
    private void mergeSortByTitle(int left, int right) {

        if (left >= right)
            return;

        int mid = (left + right) / 2;

        mergeSortByTitle(left, mid);
        mergeSortByTitle(mid + 1, right);

        mergeTitle(left, mid, right);
    }

    private void mergeTitle(int left, int mid, int right) {

        Content[] temp = new Content[right - left + 1];

        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {

            if (catalog[i].getTitle().compareToIgnoreCase(catalog[j].getTitle()) <= 0)
                temp[k++] = catalog[i++];
            else
                temp[k++] = catalog[j++];
        }

        while (i <= mid)
            temp[k++] = catalog[i++];

        while (j <= right)
            temp[k++] = catalog[j++];

        for (int x = 0; x < temp.length; x++)
            catalog[left + x] = temp[x];
    }

    // MERGE SORT BY RATING
    private void mergeSortByRating(Content[] arr, int left, int right) {

        if (left >= right)
            return;

        int mid = (left + right) / 2;

        mergeSortByRating(arr, left, mid);
        mergeSortByRating(arr, mid + 1, right);

        mergeRating(arr, left, mid, right);
    }

    private void mergeRating(Content[] arr, int left, int mid, int right) {

        Content[] temp = new Content[right - left + 1];

        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {

            if (arr[i].getRating() >= arr[j].getRating())
                temp[k++] = arr[i++];
            else
                temp[k++] = arr[j++];
        }

        while (i <= mid)
            temp[k++] = arr[i++];

        while (j <= right)
            temp[k++] = arr[j++];

        for (int x = 0; x < temp.length; x++)
            arr[left + x] = temp[x];
    }
}