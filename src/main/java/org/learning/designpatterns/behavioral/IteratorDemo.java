package org.learning.designpatterns.behavioral;

import java.util.NoSuchElementException;

public class IteratorDemo {

    public static void main(String[] args) {
        Song believer = new Song("Believer");
        Song perfect = new Song("Perfect");
        Song shapeOfYou = new Song("Shape of You");

        Playlist playlist = new Playlist(5);
        playlist.addSong(believer);
        playlist.addSong(perfect);
        playlist.addSong(shapeOfYou);

        CollectionIterator<Song> iterator = playlist.iterator();

        while (iterator.hasNext()) {
            Song song = iterator.next();
            System.out.println(song.getName());
        }
    }

}

interface CollectionIterator<T> {
    boolean hasNext();
    T next();
}

interface CollectionIterable<T> {
    CollectionIterator<T> iterator();
}

class Song {

    private final String name;

    public Song(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Playlist implements CollectionIterable<Song> {

    private final Song[] songs;
    private final int capacity;
    private int currentSize;

    public Playlist(int capacity) {
        this.songs = new Song[capacity];
        this.capacity = capacity;
    }

    public void addSong(Song song) {
        if (currentSize == capacity) {
            throw new IllegalStateException("Playlist is full");
        }
        songs[currentSize++] = song;
    }

    @Override
    public CollectionIterator<Song> iterator() {
        return new PlaylistIterator();
    }

    private class PlaylistIterator implements CollectionIterator<Song> {

        private int position = 0;

        @Override
        public boolean hasNext() {
            return position < currentSize;
        }

        @Override
        public Song next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements available");
            }
            return songs[position++];
        }
    }
}


