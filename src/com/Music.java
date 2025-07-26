package com;

import java.util.ArrayList;
import java.util.Scanner;

public class Music {
	public static void main(String[] args) {
		
		ArrayList<Song> s=new ArrayList<>();
		ArrayList<Playlist> p=new ArrayList<>();
		
		MusicPlayer m=new MusicPlayer();
		
		boolean flag=false;
		while(!flag) {
		System.out.println("======Music player Menu======");
		System.out.println("1. Add new Song");
		System.out.println("2. Update Existing Song");
		System.out.println("3. Delete Song");
		System.out.println("4. Display All Songs");
		System.out.println("5. Create New Playlist");
		System.out.println("6. Add Song to Playlist");
		System.out.println("7. Display All Playlists");
		System.out.println("8. Delete a playlist");
		System.out.println("9. Display Songs in Playlist");
		System.out.println("10. Play Song in Playlist");
		System.out.println("11. Pause Song in Playlist");
		System.out.println("12. Stop Song in Playlist");
		System.out.println("13. Exit");
		System.out.println("Enter your choice (1-13): ");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		switch(n) {
				case 1:
						System.out.println("Enter the id of song:");
						int id=sc.nextInt();
						System.out.println("Enter the title of song:");
						String t=sc.next();
						sc.nextLine();
						System.out.println("Enter the artist of song:");
						String a=sc.next();
						sc.nextLine();
						System.out.println("Enter the duration of song:");
						double du=sc.nextDouble();
						m.addSong(new Song(id,t,a,du));
						System.out.println("Added a song");
						break;
				case 2:System.out.println("Update existing song:");
						String title=sc.next();
						m.updateSong(title,s);
						break;
				case 3:System.out.println("Delete existing song:");
						title=sc.next();
						m.deleteSong(title);
						break;
				case 4:System.out.println("Displaying all songs:");
						m.displayAllSongs();
						break;
				case 5:System.out.println("Creating a new Playlist:");
						String playListName=sc.next();
						m.createPlayList(playListName);
						break;
				case 6:System.out.println("Enter playlist name to add songs");
						playListName=sc.next();
						System.out.println("Enter title of song to add:");
						title=sc.next();
						Song songs=m.getAllSongs().stream().filter(song->song.getTitle().equals(title)).findFirst().orElse(null);
						if(songs!=null) {
							m.addSongToPlaylist(playListName,songs);
						}
						else {
							System.out.println("Song is not found");
						}
						
						break;
				case 7:System.out.println("Displaying all playlists");
						m.displayAllPlaylists();
					break;
				case 8:System.out.println("Enter the playlist to delete");
						playListName=sc.next();
						m.deletePlayList(playListName);
					break;
				case 9:System.out.println("Enter playlist name to display songs");
				       playListName=sc.next();
				       Playlist p1=m.getPlayList(playListName);
				       if(p1!=null) {
				    	   p1.displaySongs();
				       }
				       else {
				    	   System.out.println("Playlist not found");
				       }
					break;
				case 10:System.out.println("Enter playlist name to play songs");
						playListName=sc.next();
						p1=m.getPlayList(playListName);
						if(p1.getPlaylistSongs().size()>0) {
							m.playPlayList(playListName);
						}
						else {
							System.out.println("Empty Playlist");
						}
						break;
				case 11:System.out.println("Enter playlist name to pause songs");
						playListName=sc.next();
						p1=m.getPlayList(playListName);
						if(p1.getPlaylistSongs().size()>0) {
							p1.pause(p1.getPlaylistSongs().getFirst().getTitle());
						}
						else System.out.println("No song is playing");
						break;
				case 12:System.out.println("Enter playlist name to stop song");
						playListName=sc.next();
						p1=m.getPlayList(playListName);
						if(p1.getPlaylistSongs().size()>0) {
							p1.stop(p1.getPlaylistSongs().getFirst().getTitle());
						}
						else System.out.println("No song is playing");
						break;
				case 13: flag=true;
				System.out.println("Exited the menu");
					return;
				default:
					System.out.println("Invalid option");
			}
		}
	}
}
