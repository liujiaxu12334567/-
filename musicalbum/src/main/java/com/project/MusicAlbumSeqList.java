package com.project;

public class MusicAlbumSeqList {
    private MusicAlbum[] data;
    private int size;
    private int capacity;

    public MusicAlbumSeqList() {
        this(16);
    }

    public MusicAlbumSeqList(int initialCapacity) {
        this.capacity = initialCapacity;
        this.data = new MusicAlbum[capacity];
        this.size = 0;
    }

    // 添加元素
    public void add(MusicAlbum album) {
        if (size >= capacity) {
            resize();
        }
        data[size++] = album;
    }

    // 获取元素
    public MusicAlbum get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return data[index];
    }

    // 设置元素
    public void set(int index, MusicAlbum album) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        data[index] = album;
    }

    // 删除元素
    public MusicAlbum remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        MusicAlbum removed = data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[--size] = null;
        return removed;
    }

    // 获取大小
    public int size() {
        return size;
    }

    // 是否为空
    public boolean isEmpty() {
        return size == 0;
    }

    // 清空列表
    public void clear() {
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }
        size = 0;
    }

    // 转换为数组
    public MusicAlbum[] toArray() {
        MusicAlbum[] result = new MusicAlbum[size];
        System.arraycopy(data, 0, result, 0, size);
        return result;
    }

    // 数组扩容
    private void resize() {
        capacity *= 2;
        MusicAlbum[] newData = new MusicAlbum[capacity];
        System.arraycopy(data, 0, newData, 0, size);
        data = newData;
    }
}