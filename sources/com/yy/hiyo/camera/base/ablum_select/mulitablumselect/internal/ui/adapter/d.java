package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter;

import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CursorAdapter;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Album;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class d extends CursorAdapter {
    private final Drawable a;

    public d(Context r1, Cursor r2, boolean r3) {
        super(r1, r2, r3);
        this.a = r1.getResources().getDrawable(R.drawable.default_error_status);
    }

    @Override // android.widget.CursorAdapter
    public void bindView(View r10, Context r11, Cursor r12) {
        Album r13 = Album.valueOf(r12);
        ((TextView) r10.findViewById(R.id.album_name)).setText(r13.getDisplayName(r11));
        ((TextView) r10.findViewById(R.id.album_media_count)).setText(String.valueOf(r13.getCount()));
        if (p1.E(r13.getCoverPath()) == false) goto L6;
        return;
    L6:
        if (w1.e0(r13.getCoverPath()) == false) goto L8;
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.a r3 = com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().n;
        int r5 = r11.getResources().getDimensionPixelSize(R.dimen.media_grid_size);
        Drawable r6 = this.a;
        YYImageView r7 = (YYImageView) r10.findViewById(R.id.album_cover);
        Uri r8 = Uri.parse(r13.getCoverPath());
    L9:
        r3.c(r11, r5, r6, r7, r8);
        return;
    L8:
        r3 = com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().n;
        r5 = r11.getResources().getDimensionPixelSize(R.dimen.media_grid_size);
        r6 = this.a;
        r7 = (YYImageView) r10.findViewById(R.id.album_cover);
        r8 = Uri.fromFile(new File(r13.getCoverPath()));
        goto L9
    }

    @Override // android.widget.CursorAdapter
    public View newView(Context r2, Cursor r3, ViewGroup r4) {
        return LayoutInflater.from(r2).inflate(R.layout.album_list_item, r4, false);
    }
}
