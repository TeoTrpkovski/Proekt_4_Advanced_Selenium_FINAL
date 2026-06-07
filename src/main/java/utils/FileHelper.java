package utils;

import java.io.File;

public class FileHelper {

    private static final String DOWNLOAD_PATH =
            System.getProperty("user.dir") + "/downloads";

    public static boolean isFileDownloaded(String fileName) {

        File dir = new File(DOWNLOAD_PATH);

        File[] files = dir.listFiles();

        if (files == null) return false;

        for (File file : files) {
            if (file.getName().equals(fileName)) {
                return true;
            }
        }

        return false;
    }

    public static void deleteFile(String filePath) {

        File file = new File(filePath);

        if (file.exists()) {
            file.delete();
        }
    }

    public static String getLatestDownloadedFile() {

        File dir = new File(DOWNLOAD_PATH);

        File[] files = dir.listFiles();

        if (files == null || files.length == 0) {
            return null;
        }

        File lastModified = files[0];

        for (File file : files) {
            if (file.lastModified() > lastModified.lastModified()) {
                lastModified = file;
            }
        }

        return lastModified.getName();
    }

    public static boolean waitForFileDownload(String fileName, int timeoutSeconds) {

        int time = 0;

        while (time < timeoutSeconds) {

            if (isFileDownloaded(fileName)) {
                return true;
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            time++;
        }

        return false;
    }
}