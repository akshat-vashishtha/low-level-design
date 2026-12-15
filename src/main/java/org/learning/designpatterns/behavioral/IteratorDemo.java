package org.learning.designpatterns.behavioral;

public class IteratorDemo {

    public static void main(String[] args) {
        Song believer = new Song("Believer");
        Song perfect = new Song("Perfect");
        Song shapeOfYou = new Song("Shape of You");

        CollectionIterable collectionIterable = new Playlist(5);
        collectionIterable.addElement(believer);
        collectionIterable.addElement(perfect);
        collectionIterable.addElement(shapeOfYou);

        CollectionIterator iterator = collectionIterable.iterator();

        while (iterator.hasNext()) {
            Song song = (Song)iterator.next();
            System.out.println(song.getName());
        }
    }

}

interface CollectionIterator {
        boolean hasNext();
        Object next();
}

interface CollectionIterable {
    CollectionIterator iterator();
    Object getElement(int index);
    int size();
     void addElement(Object object);
}

class Song {

    private String name;

    public Song(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Playlist implements CollectionIterable {

    private Song[] songs;
    private int capacity;
    private int currentSize;

    public Playlist(int capacity) {
        songs = new Song[capacity];
        this.capacity = capacity;
    }

    @Override
    public void addElement(Object song) {
        if (currentSize == capacity) {
            throw new IllegalStateException("Playlist is full");
        }
        songs[currentSize] = (Song) song;
        currentSize++;
    }

    public Song[] getSongs() {
        return songs;
    }

    @Override
    public CollectionIterator iterator() {
        return new PlaylistIterator(this);
    }

    @Override
    public Object getElement(int index) {
        return songs[index];
    }

    @Override
    public int size() {
        return currentSize;
    }

}

class PlaylistIterator implements CollectionIterator {

    private CollectionIterable collectionIterable;
    private int position;

    public PlaylistIterator(CollectionIterable collectionIterable) {
        this.collectionIterable = collectionIterable;
        this.position = 0;
    }

    @Override
    public boolean hasNext() {
        return position < collectionIterable.size();
    }

    @Override
    public Object next() {
        if (!hasNext()) {
            throw new IllegalStateException("No more elements available");
        }
        return collectionIterable.getElement(position++);
    }
}


