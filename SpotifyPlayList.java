import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class SpotifyPlaylist {

    private static ArrayList<String> playlist = new ArrayList<>();
    private static Stack<ArrayList<String>> undoStack = new Stack<>();
    private static Stack<ArrayList<String>> redoStack = new Stack<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- Spotify Playlist Menu ---");
            System.out.println("1. Add song");
            System.out.println("2. Remove last song");
            System.out.println("3. Undo");
            System.out.println("4. Redo");
            System.out.println("5. View playlist");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1 -> addSong();
                case 2 -> removeLastSong();
                case 3 -> undo();
                case 4 -> redo();
                case 5 -> viewPlaylist();
                case 6 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);
    }

    private static void addSong() {
        System.out.print("Enter song name: ");
        String song = sc.nextLine();
        pushUndoState();
        playlist.add(song);
        redoStack.clear();
        System.out.println("\"" + song + "\" added to playlist.");
    }

    private static void removeLastSong() {
        if (playlist.isEmpty()) {
            System.out.println("Playlist is empty. Nothing to remove.");
            return;
        }
        pushUndoState();
        String removedSong = playlist.remove(playlist.size() - 1);
        redoStack.clear();
        System.out.println("\"" + removedSong + "\" removed from playlist.");
    }

    private static void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }
        pushRedoState();
        playlist = undoStack.pop();
        System.out.println("Undo successful.");
    }

    private static void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo.");
            return;
        }
        pushUndoState();
        playlist = redoStack.pop();
        System.out.println("Redo successful.");
    }

    private static void viewPlaylist() {
        if (playlist.isEmpty()) {
            System.out.println("Playlist is empty.");
            return;
        }
        System.out.println("\n--- Current Playlist ---");
        for (int i = 0; i < playlist.size(); i++) {
            System.out.println((i + 1) + ". " + playlist.get(i));
        }
    }

  
    private static void pushUndoState() {
        undoStack.push(new ArrayList<>(playlist)); 
    }

  
    private static void pushRedoState() {
        redoStack.push(new ArrayList<>(playlist)); 
    }
}