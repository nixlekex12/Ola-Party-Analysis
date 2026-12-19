package com.yy.hiyo.camera.audio.util;

import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import com.yy.hiyo.camera.audio.Music;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    private static final String[] a = null;

    static {
        a = new String[]{String.valueOf(61440), String.valueOf(60000)};
    }

    @NonNull
    public static List<Music> a(Context r16, String r17) {
        ArrayList r0 = new ArrayList();
        Cursor r1 = r16.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "is_music", "title", "artist", "album", "album_id", "_data", "_display_name", "_size", "duration"}, "_size >= ? AND duration >= ? AND _data LIKE ?", new String[]{String.valueOf(61440), String.valueOf(60000), "%" + r17 + "%"}, "title_key");
        if (r1 != null) goto L6;
        return r0;
    L6:
        if (r1.moveToNext() == false) goto L11;
        if (r1.getInt(r1.getColumnIndex("is_music")) == 0) goto L6;
        long r2 = r1.getLong(r1.getColumnIndex("_id"));
        String r4 = r1.getString(r1.getColumnIndex("title"));
        String r5 = r1.getString(r1.getColumnIndex("artist"));
        String r6 = r1.getString(r1.getColumnIndex("album"));
        long r8 = r1.getLong(r1.getColumnIndex("album_id"));
        long r10 = r1.getLong(r1.getColumnIndex("duration"));
        String r12 = r1.getString(r1.getColumnIndex("_data"));
        String r13 = r1.getString(r1.getColumnIndex("_display_name"));
        long r14 = r1.getLong(r1.getColumnIndex("_size"));
        Music r7 = new Music();
        r7.setSongId(r2);
        r7.setType(0);
        r7.setTitle(r4);
        r7.setArtist(r5);
        r7.setAlbum(r6);
        r7.setAlbumId(r8);
        r7.setDuration(r10);
        r7.setPath(r12);
        r7.setFileName(r13);
        r7.setFileSize(r14);
        r0.add(r7);
        goto L6
    L11:
        r1.close();
        return r0;
    }

    @NonNull
    public static List<Music> b(Context r16) {
        ArrayList r0 = new ArrayList();
        Cursor r1 = r16.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "is_music", "title", "artist", "album", "album_id", "_data", "_display_name", "_size", "duration"}, "_size >= ? AND duration >= ?", new String[]{String.valueOf(61440), String.valueOf(60000)}, "title_key");
        if (r1 != null) goto L6;
        return r0;
    L6:
        if (r1.moveToNext() == false) goto L11;
        if (r1.getInt(r1.getColumnIndex("is_music")) == 0) goto L6;
        long r2 = r1.getLong(r1.getColumnIndex("_id"));
        String r4 = r1.getString(r1.getColumnIndex("title"));
        String r5 = r1.getString(r1.getColumnIndex("artist"));
        String r6 = r1.getString(r1.getColumnIndex("album"));
        long r8 = r1.getLong(r1.getColumnIndex("album_id"));
        long r10 = r1.getLong(r1.getColumnIndex("duration"));
        String r12 = r1.getString(r1.getColumnIndex("_data"));
        String r13 = r1.getString(r1.getColumnIndex("_display_name"));
        long r14 = r1.getLong(r1.getColumnIndex("_size"));
        Music r7 = new Music();
        r7.setSongId(r2);
        r7.setType(0);
        r7.setTitle(r4);
        r7.setArtist(r5);
        r7.setAlbum(r6);
        r7.setAlbumId(r8);
        r7.setDuration(r10);
        r7.setPath(r12);
        r7.setFileName(r13);
        r7.setFileSize(r14);
        r0.add(r7);
        goto L6
    L11:
        r1.close();
        return r0;
    }
}
