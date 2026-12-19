package com.yy.hiyo.user.profile.instagramphotos;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class InstagramPhotosWindow extends DefaultWindow {
    private Context a;
    private com.yy.hiyo.user.profile.instagramphotos.a b;
    private SimpleTitleBar c;
    private RecyclerView d;

    class a implements c.InterfaceC2408c {
        final /* synthetic */ List a;
        final /* synthetic */ InstagramPhotosWindow b;

        a(InstagramPhotosWindow r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.user.profile.instagramphotos.c.InterfaceC2408c
        public void a(View r3, int r4) {
            InstagramPhotosWindow.uc(this.b).mo(r3, this.a, r4);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ InstagramPhotosWindow a;

        b(InstagramPhotosWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            InstagramPhotosWindow.uc(this.a).onBack();
        }
    }

    public InstagramPhotosWindow(Context r2, com.yy.hiyo.user.profile.instagramphotos.a r3) {
        super(r2, r3, "InstagramPhotos");
        this.a = r2;
        this.b = r3;
        wc();
    }

    static /* synthetic */ com.yy.hiyo.user.profile.instagramphotos.a uc(InstagramPhotosWindow r0) {
        return r0.b;
    }

    private void wc() {
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.window_instagram_photos, null);
        this.c = (SimpleTitleBar) r0.findViewById(R.id.stb_title);
        this.d = (RecyclerView) r0.findViewById(R.id.recycler_view_ins_photo);
        xc();
        this.d.addItemDecoration(new com.yy.hiyo.user.profile.instagramphotos.b(this.a));
        GridLayoutManager r1 = new GridLayoutManager(this.a, 4);
        this.d.setLayoutManager(r1);
        getBaseLayer().addView(r0);
    }

    private void xc() {
        this.c.setLeftTitle(x0.k(R.string.profile_ins_photos_title));
        this.c.C3(R.drawable.icon_nav_back, new b(this));
    }

    public void Ac(List<String> r2, List<String> r3) {
        c r0 = new c(r2);
        this.d.setAdapter(r0);
        r0.u(new a(this, r3));
    }
}
