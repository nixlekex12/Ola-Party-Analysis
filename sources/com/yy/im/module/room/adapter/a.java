package com.yy.im.module.room.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class a extends BaseAdapter {
    private Context a;
    private List<com.yy.hiyo.emotion.base.emoji.a> b;

    /* JADX INFO: renamed from: com.yy.im.module.room.adapter.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C2564a {
    }

    private static final class b {
        RecycleImageView a;

        private b() {
        }

        /* synthetic */ b(C2564a r1) {
            this();
        }
    }

    public a(Context r2) {
        this.b = new ArrayList();
        this.a = r2;
    }

    public void a(List<com.yy.hiyo.emotion.base.emoji.a> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.size() <= 0) goto L8;
        this.b.clear();
        this.b.addAll(r2);
        notifyDataSetChanged();
        return;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int r2) {
        return this.b.get(r2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    @Override // android.widget.Adapter
    public View getView(int r4, View r5, ViewGroup r6) {
        if (r5 != null) goto L4;
        b r7 = new b(null);
        View r8 = LayoutInflater.from(this.a).inflate(R.layout.layout_msg_emotion_item, null);
        r7.a = (RecycleImageView) r8.findViewById(R.id.emotion);
        r8.setTag(r7);
    L5:
        com.yy.hiyo.emotion.base.emoji.a r9 = this.b.get(r4);
        if (r9.b() != 0) goto L8;
        r7.a.setImageResource(R.drawable.ww_emotion_del);
    L9:
        return r8;
    L8:
        r7.a.setImageResource(r9.b());
        goto L9
    L4:
        b r10 = (b) r5.getTag();
        r8 = r5;
        r7 = r10;
        goto L5
    }
}
