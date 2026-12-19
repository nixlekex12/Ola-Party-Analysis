package com.yy.hiyo.channel.component.mention.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.bottombar.InputDialog;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class a extends InputDialog {
    private RecyclerView e0;
    private com.yy.hiyo.channel.component.mention.ui.b f0;
    private c g0;
    private View h0;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.mention.ui.a$a, reason: collision with other inner class name */
    class C1322a implements com.yy.hiyo.channel.component.mention.ui.b.InterfaceC1323b {
        final /* synthetic */ j a;
        final /* synthetic */ a b;

        C1322a(a r1, j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.component.mention.ui.b.InterfaceC1323b
        public void a(String r8, long r9, boolean r11, String r12) {
            if (a.h2(this.b) == null) goto L8;
            a.h2(this.b).a(r8, r9, r11, r12);
            j r10 = this.a;
            if (r10 == null) goto L9;
            RoomTrack.INSTANCE.reportAtListClick(r10.e(), String.valueOf(this.a.t3().d4()));
            return;
        L9:
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    public interface c {
        void a(String r1, long r2, boolean r4, String r5);
    }

    public a(@NotNull Context r3, j r4) {
        super(r3);
        this.h0 = LayoutInflater.from(getContext()).inflate(R.layout.layout_mention_list, null);
        com.yy.hiyo.channel.component.mention.ui.b r5 = new com.yy.hiyo.channel.component.mention.ui.b();
        this.f0 = r5;
        r5.u(new C1322a(this, r4));
        RecyclerView r6 = (RecyclerView) this.h0.findViewById(R.id.rv_mention);
        this.e0 = r6;
        r6.setAdapter(this.f0);
        LinearLayoutManager r7 = new LinearLayoutManager(getContext());
        this.e0.setLayoutManager(r7);
    }

    static /* synthetic */ c h2(a r0) {
        return r0.g0;
    }

    public void i2(c r1) {
        this.g0 = r1;
    }

    public void j2(List<com.yy.hiyo.channel.component.mention.bean.a> r4, j r5) {
        J0().removeAllViews();
        if (r4 != null) goto L6;
        J0().setVisibility(8);
        return;
    L6:
        if (r5 == null) goto L8;
        RoomTrack.INSTANCE.reportAtListShow(r5.e(), String.valueOf(r5.t3().d4()));
    L8:
        J0().setVisibility(0);
        J0().addView(this.h0);
        this.f0.setData(r4);
        FrameLayout.LayoutParams r6 = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
        if (I0() == null) goto L11;
        int r7 = I0().getHeight() + 0;
    L13:
        if (this.f0.getItemCount() > 5) goto L15;
        r6.gravity = 80;
        this.h0.setPadding(0, 0, 0, r7);
        View r8 = this.h0;
        int r9 = R.color.transparent;
    L16:
        r8.setBackgroundResource(r9);
        findViewById(R.id.fl_mention_out).setOnClickListener(new b(this));
        return;
    L15:
        r6.gravity = 48;
        this.h0.setPadding(0, 0, 0, r7);
        r8 = this.h0;
        r9 = R.color.white;
        goto L16
    L11:
        r7 = 0;
        goto L13
    }
}
