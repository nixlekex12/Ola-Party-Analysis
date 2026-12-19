package com.yy.hiyo.channel.component.invite.online.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.component.seat.holder.n;

/* JADX INFO: loaded from: classes6.dex */
public class k extends n<a, b> {
    private int b;
    private int c;

    public static class a {
        public a() {
        }
    }

    static class b extends YYView implements com.yy.hiyo.channel.component.seat.holder.a<a> {
        public b(Context r1) {
            super(r1);
        }

        public void b(a r1) {
        }

        @Override // com.yy.hiyo.channel.component.seat.holder.a
        public /* bridge */ /* synthetic */ void setData(a r1) {
            b(r1);
        }
    }

    public k(int r1, int r2) {
        this.c = r1;
        this.b = r2;
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.n
    public /* bridge */ /* synthetic */ View q(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        return u(r1, r2);
    }

    public b u(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
        b r5 = new b(r4.getContext());
        r5.setLayoutParams(new ViewGroup.LayoutParams(this.c, this.b));
        return r5;
    }
}
