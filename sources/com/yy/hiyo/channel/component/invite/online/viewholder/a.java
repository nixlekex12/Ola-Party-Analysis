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
import com.yy.hiyo.channel.component.seat.holder.n;

/* JADX INFO: loaded from: classes6.dex */
public class a extends n<C1315a, b> {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.online.viewholder.a$a, reason: collision with other inner class name */
    public static class C1315a {
        String a;
        String b;

        public C1315a(String r1, String r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public static class b extends YYConstraintLayout implements com.yy.hiyo.channel.component.seat.holder.a<C1315a> {
        YYTextView d;
        YYTextView f;

        b(Context r1) {
            super(r1);
            r3(null);
        }

        @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
        public /* bridge */ /* synthetic */ String getWindowName() {
            return com.yy.base.memoryrecycle.views.e.b(this);
        }

        public void r3(@Nullable AttributeSet r3) {
            View.inflate(getContext(), R.layout.room_online_count_title_item, this);
            setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            this.d = (YYTextView) findViewById(R.id.tvTitle);
            this.f = (YYTextView) findViewById(R.id.tvCount);
        }

        /* JADX INFO: renamed from: setData, reason: avoid collision after fix types in other method */
        public void setData2(C1315a r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            this.d.setText(r3.a);
            this.f.setText(r3.b);
        }

        @Override // com.yy.hiyo.channel.component.seat.holder.a
        public /* bridge */ /* synthetic */ void setData(C1315a r1) {
            setData2(r1);
        }
    }

    public a() {
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.n
    public /* bridge */ /* synthetic */ View q(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        return u(r1, r2);
    }

    public b u(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        return new b(r2.getContext());
    }
}
