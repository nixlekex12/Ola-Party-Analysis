package com.yy.hiyo.channel.component.music.addmusic.utils;

import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.appbase.permission.helper.e;
import com.yy.appbase.permission.helper.j;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.component.music.addmusic.mvp.AddMusicPresenter;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final enum ScanMusicManager extends Enum<ScanMusicManager> {
    private static final /* synthetic */ ScanMusicManager[] $VALUES = null;
    public static final ScanMusicManager INSTANCE = null;
    private com.yy.hiyo.channel.component.music.addmusic.utils.a mScanner;
    private List<String> musicSuffixList;

    class a extends j {
        final /* synthetic */ Context a;
        final /* synthetic */ AddMusicPresenter.e b;
        final /* synthetic */ ScanMusicManager c;

        a(ScanMusicManager r1, Context r2, AddMusicPresenter.e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r3) {
            this.c.updateMediaInternal(this.a, this.b);
        }
    }

    class b implements com.yy.hiyo.channel.component.music.addmusic.utils.a.InterfaceC1328a {
        final /* synthetic */ long a;
        final /* synthetic */ AddMusicPresenter.e b;
        final /* synthetic */ ScanMusicManager c;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                AddMusicPresenter.e r0 = this.a.b;
                if (r0 == null) goto L5;
                r0.a();
            L5:
                ScanMusicManager.access$002(this.a.c, null);
            }
        }

        b(ScanMusicManager r1, long r2, AddMusicPresenter.e r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.hiyo.channel.component.music.addmusic.utils.a.InterfaceC1328a
        public void a() {
            m.l("ScanMusicManager", "onScanFinish time=%d", new Object[]{Long.valueOf(System.currentTimeMillis() - this.a)});
            u.W(new a(this));
        }
    }

    static {
        ScanMusicManager r0 = new ScanMusicManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new ScanMusicManager[]{r0};
    }

    private ScanMusicManager(String r4, int r5) {
        super(r4, r5);
        this.musicSuffixList = new ArrayList(Arrays.asList(new String[]{"wav", "mp3", "aac", "m4a"}));
    }

    static /* synthetic */ com.yy.hiyo.channel.component.music.addmusic.utils.a access$002(ScanMusicManager r0, com.yy.hiyo.channel.component.music.addmusic.utils.a r1) {
        r0.mScanner = r1;
        return r1;
    }

    public static ScanMusicManager valueOf(String r1) {
        return (ScanMusicManager) Enum.valueOf(ScanMusicManager.class, r1);
    }

    public static ScanMusicManager[] values() {
        return (ScanMusicManager[]) $VALUES.clone();
    }

    public List<MusicPlaylistDBBean> getMusicData(Context r12) {
        ArrayList r1 = new ArrayList();
        HashMap r2 = new HashMap();
        Cursor r13 = r12.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, null, null, "is_music");     // Catch: Exception -> L23
        if (r13 != null) goto L6;
    L25:
        return r1;
    L6:
        if (r13.moveToNext() == false) goto L21;
        MusicPlaylistDBBean r5 = new MusicPlaylistDBBean();     // Catch: Exception -> L23
        if (r13.getLong(r13.getColumnIndexOrThrow("_size")) < 1048576) goto L6;
        String r6 = r13.getString(r13.getColumnIndexOrThrow("_display_name"));     // Catch: Exception -> L23
        if (p1.E(r6) == true) goto L6;
        String r7 = r6.substring(r6.lastIndexOf(".") + 1);     // Catch: Exception -> L23
        if (g.f == false) goto L15;
        m.l("ScanMusicManager", "MusicPlaylistDBBean=%s, displayName=%s, suffix=%s", new Object[]{r5, r6, r7});     // Catch: Exception -> L23
    L15:
        if (this.musicSuffixList.contains(r7) == false) goto L6;
        String r8 = r13.getString(r13.getColumnIndexOrThrow("title"));     // Catch: Exception -> L23
        if (r2.containsKey(r8) == false) goto L19;
        int r9 = ((Integer) r2.get(r8)).intValue();     // Catch: Exception -> L23
        r2.put(r8, Integer.valueOf(r9 + 1));     // Catch: Exception -> L23
        r8 = r8 + "(" + r9 + ")";     // Catch: Exception -> L23
    L20:
        r5.setMusicName(r8);     // Catch: Exception -> L23
        r5.setSinger(r13.getString(r13.getColumnIndexOrThrow("artist")));     // Catch: Exception -> L23
        r5.setMusicPath(r13.getString(r13.getColumnIndexOrThrow("_data")));     // Catch: Exception -> L23
        r5.setContentUri(ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, r13.getLong(r13.getColumnIndex("_id"))).toString());     // Catch: Exception -> L23
        r5.setDuration(r13.getInt(r13.getColumnIndexOrThrow("duration")));     // Catch: Exception -> L23
        r1.add(r5);     // Catch: Exception -> L23
        goto L6
    L19:
        r2.put(r8, 1);     // Catch: Exception -> L23
        goto L20
    L21:
        r13.close();     // Catch: Exception -> L23
    L23:
        e = move-exception;
        m.l("ScanMusicManager", "getMusicData exception=%s", new Object[]{e});
        goto L25
    }

    public void stopScan() {
        m.l("ScanMusicManager", "stopScan", new Object[0]);
        com.yy.hiyo.channel.component.music.addmusic.utils.a r0 = this.mScanner;
        if (r0 == null) goto L6;
        r0.a();
        this.mScanner = null;
        return;
    }

    public void updateMedia(Context r3, AddMusicPresenter.e r4) {
        e.d((Activity) r3, new a(this, r3, r4));
    }

    public void updateMediaInternal(Context r7, AddMusicPresenter.e r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        long r0 = System.currentTimeMillis();
        String r2 = Environment.getExternalStorageDirectory().getAbsolutePath();
        if (p1.E(r2) == true) goto L8;
        m.l("ScanMusicManager", "path = %s", new Object[]{r2});
        this.mScanner = new com.yy.hiyo.channel.component.music.addmusic.utils.a(r7, new File(r2), new b(this, r0, r8));
        return;
    }
}
