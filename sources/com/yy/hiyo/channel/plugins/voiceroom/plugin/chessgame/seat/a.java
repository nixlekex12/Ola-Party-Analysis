package com.yy.hiyo.channel.plugins.voiceroom.plugin.chessgame.seat;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.component.seat.b;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.h;
import com.yy.hiyo.channel.component.seat.i;
import com.yy.hiyo.mvp.base.e;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.f;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class a implements b {
    private View a;
    private ArrayList<h<SeatItem>> b;
    private int c;
    private int d;
    private int f;
    private int g;
    private int h;
    private c i;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.voiceroom.plugin.chessgame.seat.a$a, reason: collision with other inner class name */
    class ViewOnAttachStateChangeListenerC1664a implements View.OnAttachStateChangeListener {
        final /* synthetic */ a a;

        ViewOnAttachStateChangeListenerC1664a(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View r1) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View r2) {
            Iterator r3 = a.a(this.a).iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ((h) r3.next()).onViewDetach();
            goto L4
        }
    }

    public a(c r3) {
        this.b = new ArrayList(8);
        this.i = r3;
    }

    static /* synthetic */ ArrayList a(a r0) {
        return r0.b;
    }

    private com.yy.hiyo.channel.plugins.voiceroom.plugin.chessgame.c b(int r6) {
        switch(r6) {
            case 0: goto L14;
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L7;
            default: goto L5;
        };
    L7:
        View r1 = this.a;
        int r2 = R.id.item7;
    L15:
        View r3 = r1.findViewById(r2);
    L16:
        if (r3 == null) goto L31;
        if (r6 != 0) goto L19;
        int r0 = this.d;
    L20:
        if (r6 != 0) goto L22;
        int r4 = this.g;
    L24:
        if (r6 >= 4) goto L26;
        float r5 = 4.0f;
    L27:
        int r7 = w0.d(r5);
        r3.getLayoutParams().width = r4;
        com.yy.hiyo.channel.plugins.voiceroom.plugin.chessgame.c r8 = new com.yy.hiyo.channel.plugins.voiceroom.plugin.chessgame.c(r3, r6, this.i);
        r8.z0(r0, r7);
        return r8;
    L26:
        r5 = 9.0f;
        goto L27
    L22:
        r4 = this.h;
        goto L24
    L19:
        r0 = this.c;
        goto L20
    L31:
        return null;
    L8:
        r1 = this.a;
        r2 = R.id.item6;
        goto L15
    L9:
        r1 = this.a;
        r2 = R.id.item5;
        goto L15
    L10:
        r1 = this.a;
        r2 = R.id.item4;
        goto L15
    L11:
        r1 = this.a;
        r2 = R.id.item3;
        goto L15
    L12:
        r1 = this.a;
        r2 = R.id.item2;
        goto L15
    L13:
        r1 = this.a;
        r2 = R.id.item1;
        goto L15
    L14:
        r1 = this.a;
        r2 = R.id.item0;
        goto L15
    L5:
        if (g.f == true) goto L30;
        r3 = null;
        goto L16
    L30:
        throw new IllegalArgumentException("illegal seat index" + r6);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public Map<Long, Point> F2(boolean r9) {
        HashMap r0 = new HashMap();
        int[] r1 = new int[2];
        int r3 = 0;
    L4:
        if (r3 >= this.b.size()) goto L9;
        h<SeatItem> r4 = this.b.get(r3);
        CircleImageView r5 = r4.E();
        f.a.a(r5, r9, r1);
        SeatItem r6 = r4.getData();
        if (r6 == null) goto L8;
        r0.put(Long.valueOf(r6.uid), new Point(r1[0], r1[1]));
    L8:
        r3 = r3 + 1;
        goto L4
    L9:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ void P5(int r1, int r2, String r3) {
        com.yy.hiyo.channel.component.seat.a.c(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void Q4(int r2) {
        h<SeatItem> r3 = this.b.get(r2);
        if (r3 == null) goto L6;
        r3.j0();
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void W7(int r2, SeatItem r3) {
        if (r2 >= 0) goto L4;
        return;
    L4:
        if (r2 >= this.b.size()) goto L8;
        this.b.get(r2).X(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void a1(int r2) {
        h<SeatItem> r3 = this.b.get(r2);
        if (r3 == null) goto L6;
        r3.l0();
        return;
    }

    public void c(i r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        Iterator<h<SeatItem>> r0 = this.b.iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        h<SeatItem> r1 = r0.next();
        r1.d0(r4.getRoomId());
        r1.c0(r4);
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void createView(Context r6, ViewGroup r7) {
        if (r6 == null) goto L10;
        if (r7 != null) goto L6;
        return;
    L6:
        if (this.a == null) goto L8;
        return;
    L8:
        int r0 = w0.j(r6);
        int r1 = r0 / 9;
        this.c = r1;
        int r2 = r1 * 2;
        this.d = r2;
        int r3 = (r0 - (r1 * 6)) / 12;
        this.f = r3;
        this.g = r2 + (r3 * 2);
        int r4 = r0 / 6;
        this.h = r4;
        int r5 = r4 / 2;
        View.inflate(r6, R.layout.voice_room_chess_stage_channel, r7);
        View r8 = r7.findViewById(R.id.chess_stage);
        this.a = r8;
        ViewGroup.MarginLayoutParams r9 = (ViewGroup.MarginLayoutParams) r8.getLayoutParams();
        int r10 = this.f;
        r9.leftMargin = r10;
        r9.rightMargin = r10;
        ViewGroup.MarginLayoutParams r11 = (ViewGroup.MarginLayoutParams) this.a.findViewById(R.id.row1).getLayoutParams();
        r11.leftMargin = r5;
        r11.rightMargin = r5;
        this.b.add(b(0));
        this.b.add(b(1));
        this.b.add(b(2));
        this.b.add(b(3));
        this.b.add(b(4));
        this.b.add(b(5));
        this.b.add(b(6));
        this.b.add(b(7));
        this.a.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1664a(this));
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void destroy() {
        ArrayList<h<SeatItem>> r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L19;
        Iterator r1 = new ArrayList(this.b).iterator();
    L9:
        if (r1.hasNext() == false) goto L20;
        h r2 = (h) r1.next();
        if (r2 == null) goto L9;
        r2.destroy();
        goto L9
    L20:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ j getChannel() {
        return com.yy.hiyo.channel.component.seat.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public int getSeatFaceSize() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public int getVisibility() {
        View r0 = this.a;
        if (r0 != null) goto L5;
        return 8;
    L5:
        return r0.getVisibility();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public View k6() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void la(List<SeatItem> r5) {
        if (r.f(r5) == true) goto L7;
        int r0 = Math.min(r5.size(), this.b.size());
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L9;
        this.b.get(r1).X(r5.get(r1));
        r1 = r1 + 1;
        goto L5
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ com.yy.hiyo.channel.cbase.tools.c m3(YYPlaceHolderView r1) {
        return com.yy.hiyo.channel.component.seat.a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ YYPlaceHolderView n2(int r1) {
        return com.yy.hiyo.channel.component.seat.a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void setOnLayoutChangeListener(View.OnLayoutChangeListener r2) {
        View r0 = this.a;
        if (r0 == null) goto L6;
        r0.addOnLayoutChangeListener(r2);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(e r1) {
        c((i) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r2) {
        if (r2 >= 0) goto L4;
        return null;
    L4:
        if (r2 < this.b.size()) goto L6;
        return null;
    L6:
        return this.b.get(r2).itemView;
    }
}
