package com;

import java.util.ArrayList;

public class Playlist implements Playable {
	
	
	public int playlistId;
	public String playlistName;
	public ArrayList<Song> playlistSongs;
	
	public int getPlaylistId() {
		return playlistId;
	}

	public void setPlaylistId(int playlistId) {
		this.playlistId = playlistId;
	}

	public String getPlaylistName() {
		return playlistName;
	}

	public void setPlaylistName(String playlistName) {
		this.playlistName = playlistName;
	}

	public ArrayList<Song> getPlaylistSongs() {
		return playlistSongs;
	}

	public void setPlaylistSongs(ArrayList<Song> playlistSongs) {
		this.playlistSongs = playlistSongs;
	}
	
	

	public Playlist(int playlistId, String playlistName) {
		super();
		this.playlistId = playlistId;
		this.playlistName = playlistName;
		this.playlistSongs=new ArrayList<Song>();
		//this.playlistSongs = playlistSongs;
	}
	

	public void addSong(Song song) {
		playlistSongs.add(song);
	}
	
	public void removeSong(String title) {
		playlistSongs.removeIf(song->song.getTitle().equalsIgnoreCase(title));
	}
	
	public void removeSong(int id) {
		playlistSongs.removeIf(song->song.getSongId()==id);
	}
	
	public void displaySongs() {
		if(playlistSongs.size()>0) {
			for(Song s:playlistSongs) {
				System.out.println(s);
			}
		}
		else {
			System.out.println("Empty playlist... please add songs");
		}
		
	}
	
	
	@Override
	public void play(String title) {
		for(Song p:playlistSongs) {
			if(p.getTitle().equals(title)){
				System.out.println("Playing the song with title:"+p.getTitle());
				break;
			}
			else {
				System.out.println("Song with that title is not present in playlist");
			}
		}
	}

	@Override
	public void play(int songId) {
		for(Song p:playlistSongs) {
			System.out.println("Playing the song with id:"+p.getSongId());
		}
	}

	@Override
	public void pause(String title) {
		for(Song p:playlistSongs) {
			if(p.getTitle().equals(title)) {
			System.out.println("Pausing the song with title:"+p.getTitle());
			}
		}
	}

	@Override
	public void pause(int songId) {
		for(Song p:playlistSongs) {
			System.out.println("Pausing the song with id:"+p.getSongId());
		}
		
	}

	@Override
	public void stop(String title) {
		for(Song p:playlistSongs) {
			System.out.println("Stopping the song with title:"+p.getTitle());
		}
	}

	@Override
	public void stop(int songId) {
		for(Song p:playlistSongs) {
			System.out.println("Stopping the song with id:"+p.getSongId());
		}
	}

	@Override
	public String toString() {
		return "Playlist [playlistId=" + playlistId + ", playlistName=" + playlistName + ", playlistSongs="
				+ playlistSongs + "]";
	}

	
	

}
