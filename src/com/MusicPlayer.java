package com;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MusicPlayer{
	
	ArrayList<Song> allSongs=new ArrayList<Song>();
	ArrayList<Playlist> playLists=new ArrayList<>();
	
	public void addSong(Song s) {
		allSongs.add(s);
	}
	
	public void displayAllSongs() {
		if(allSongs.size()>0) {
		for(Song s1: allSongs) {
			System.out.println(s1);
		}
		}
		else {
			System.out.println("No songs to display");
		}
	}
	
	
	public void updateSong(String title,ArrayList<Song> s) {
		for(Song song : allSongs) {
			if(song.getTitle().equals(title)) {
				song.setDuration(4.9);
			}
		}
	}
	
	public void deleteSong(String title) {
//		Iterator<Song> it = allSongs.iterator();
//		while (it.hasNext()) {
//		  Song s = it.next();
//		  if (title.equals(s.getTitle())) {
//		    it.remove();  // safe removal
//		  }
//		}
		allSongs.removeIf(song->(title.equals(song.getTitle())));
	}
	
	
	public void createPlayList(String name) {
		playLists.add(new Playlist(playLists.size()+1,name));
	}

	
	public void addSongToPlaylist(String playListName, Song s) {
			Playlist p=getPlayList(playListName);
			if(p!=null) {
				p.addSong(s);
			}
	}
	
	public Playlist getPlayList(String name) {
		for(Playlist p:playLists) {
			if(p.getPlaylistName().equals(name)) {
				return p;
			}
		}
		return null;
	}
	
	
	public void displayAllPlaylists() {
		if(playLists.size()>0) {
			for(Playlist p: playLists) {
				System.out.println(p);
				
			}
		}
		else {
			System.out.println("Playlists are not created");
		}
	}
	
	
	public void deletePlayList(String playListName){
		System.out.println("Deleted Playlist: "+playLists.removeIf(playLists->(playLists.getPlaylistName().equals(playListName))));	
	}
	
	public List<Song> getAllSongs(){
		return allSongs;
	}
	
	
	public void playPlayList(String name) {
		for(Playlist p:playLists) {
			if(p.getPlaylistSongs()!=null && p.getPlaylistName().equalsIgnoreCase(name)) {
				String x=p.playlistSongs.getFirst().getTitle();
				p.play(x);
			}
		}
		
	}
	
	
	
}
