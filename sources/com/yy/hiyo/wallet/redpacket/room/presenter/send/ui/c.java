package com.yy.hiyo.wallet.redpacket.room.presenter.send.ui;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import net.ihago.money.api.redpacket.SendGear;

/* JADX INFO: loaded from: classes9.dex */
public class c extends RecyclerView.a0 {
    private RecycleImageView b;
    private TextView c;

    public c(View r2) {
        super(r2);
        this.b = (RecycleImageView) r2.findViewById(R.id.packet_icon);
        this.c = (TextView) r2.findViewById(R.id.diamond_count);
    }

    public void s(SendGear r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        g.Q(this.b, r3.icon_url);
        this.c.setText(String.valueOf(r3.diamonds));
    }
}
