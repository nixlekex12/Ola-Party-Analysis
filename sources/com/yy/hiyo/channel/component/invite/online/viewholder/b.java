package com.yy.hiyo.channel.component.invite.online.viewholder;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.component.invite.online.viewholder.b.C1316b;
import com.yy.hiyo.channel.component.seat.holder.n;

/* JADX INFO: loaded from: classes6.dex */
public class b<V extends C1316b> extends n<a, V> {

    public static class a {
        public int a;
        public String b;
        public int c;

        public a(String r1, int r2) {
            this.b = r1;
            this.c = r2;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.online.viewholder.b$b, reason: collision with other inner class name */
    public static class C1316b extends YYConstraintLayout implements com.yy.hiyo.channel.component.seat.holder.a<a> {
        YYTextView d;

        C1316b(Context r1) {
            super(r1);
            r3(null);
        }

        public int getLayoutId() {
            return R.layout.room_online_group_title_item;
        }

        @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
        public /* bridge */ /* synthetic */ String getWindowName() {
            return com.yy.base.memoryrecycle.views.e.b(this);
        }

        public void r3(@Nullable AttributeSet r3) {
            View.inflate(getContext(), getLayoutId(), this);
            setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            this.d = (YYTextView) findViewById(R.id.tvTitle);
        }

        /* JADX INFO: renamed from: setData, reason: avoid collision after fix types in other method */
        public void setData2(a r4) {
            this.d.setText(r4.b + "(" + r4.c + ")");
        }

        @Override // com.yy.hiyo.channel.component.seat.holder.a
        public /* bridge */ /* synthetic */ void setData(a r1) {
            setData2(r1);
        }
    }

    public b() {
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.n
    public /* bridge */ /* synthetic */ View q(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        return u(r1, r2);
    }

    public V u(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        return (V) new C1316b(r2.getContext());
    }
}
