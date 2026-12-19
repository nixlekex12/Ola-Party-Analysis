package com.yy.hiyo.videorecord;

import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes9.dex */
public interface s extends com.hgrouter.service.b {
    public static final com.yy.weight.span.d Y7 = null;

    public interface a {
        View a(View r1);

        void b(View r1);
    }

    static {
        Y7 = com.yy.weight.span.d.a(-1, -1);
    }

    void BH(boolean r1);

    void Bj(b1 r1);

    i Gt(h r1, com.yy.hiyo.videorecord.base.a r2, boolean r3, Point r4, ViewGroup r5, Long r6);

    String I9();

    String Jx();

    boolean Pe(@NonNull RecyclerView r1, int r2, int r3, a r4);

    void V8(@NonNull RecyclerView r1, int r2, a r3);

    String Yn();

    d dO(d.a r1, com.yy.hiyo.videorecord.base.a r2);

    void dm(LinkedList<w> r1);

    d fF(d.a r1, com.yy.hiyo.videorecord.base.a r2, boolean r3, com.yy.weight.span.d r4, ViewGroup r5);

    boolean isPlaying();

    d or(d.a r1, com.yy.hiyo.videorecord.base.a r2, boolean r3, com.yy.weight.span.d r4, ViewGroup r5, int r6);

    void pause();

    void resume();

    void stopPreload();

    e xl();
}
