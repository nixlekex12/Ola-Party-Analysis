package com.yy.hiyo.ktvtool.list.musiclibrary.singers;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.ktvtool.base.bean.f;
import com.yy.hiyo.ktvtool.base.bean.g;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class KTVSingersPage extends YYConstraintLayout {
    private Context d;
    private RecyclerView f;
    private b g;
    private CommonStatusLayout h;
    private List<g> i;
    private YYLinearLayout j;
    private YYImageView k;
    private YYTextView l;
    private AZSidebar m;
    private Map<String, Integer> n;
    private int o;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PageType {
    }

    class a implements AZSidebar.a {
        final /* synthetic */ LinearLayoutManager a;
        final /* synthetic */ KTVSingersPage b;

        a(KTVSingersPage r1, LinearLayoutManager r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.ktvtool.list.musiclibrary.singers.AZSidebar.a
        public void a(String r4) {
            KTVSingersPage.r3(this.b).setVisibility(0);
            if (r4.equals("*") == false) goto L5;
            KTVSingersPage.s3(this.b).setVisibility(8);
            KTVSingersPage.t3(this.b).setVisibility(0);
        L6:
            Integer r5 = (Integer) KTVSingersPage.u3(this.b).get(r4);
            if (r5 != null) goto L9;
            int r6 = -1;
        L10:
            if (r6 == (-1)) goto L13;
            this.a.scrollToPositionWithOffset(r6, 0);
            return;
        L13:
            return;
        L9:
            r6 = r5.intValue();
            goto L10
        L5:
            KTVSingersPage.s3(this.b).setVisibility(0);
            KTVSingersPage.t3(this.b).setVisibility(8);
            KTVSingersPage.s3(this.b).setText(r4);
            goto L6
        }

        @Override // com.yy.hiyo.ktvtool.list.musiclibrary.singers.AZSidebar.a
        public void b() {
            KTVSingersPage.r3(this.b).setVisibility(8);
        }
    }

    public KTVSingersPage(Context r2, int r3) {
        super(r2);
        this.i = new ArrayList();
        this.n = new HashMap();
        this.d = r2;
        this.o = r3;
        v3();
    }

    static /* synthetic */ YYLinearLayout r3(KTVSingersPage r0) {
        return r0.j;
    }

    static /* synthetic */ YYTextView s3(KTVSingersPage r0) {
        return r0.l;
    }

    static /* synthetic */ YYImageView t3(KTVSingersPage r0) {
        return r0.k;
    }

    static /* synthetic */ Map u3(KTVSingersPage r0) {
        return r0.n;
    }

    private void v3() {
        View.inflate(this.d, R.layout.layout_singers_page_channel, this);
        CommonStatusLayout r0 = (CommonStatusLayout) findViewById(R.id.statuslayout);
        this.h = r0;
        r0.showLoading();
        this.j = (YYLinearLayout) findViewById(R.id.layout_letter);
        this.k = (YYImageView) findViewById(R.id.iv_letter);
        this.l = (YYTextView) findViewById(R.id.tv_letter);
        this.f = (RecyclerView) findViewById(R.id.rv_list);
        LinearLayoutManager r1 = new LinearLayoutManager(getContext());
        this.f.setLayoutManager(r1);
        b r2 = new b(this.d, this.i, this.o);
        this.g = r2;
        this.f.setAdapter(r2);
        AZSidebar r3 = (AZSidebar) findViewById(R.id.sidebar);
        this.m = r3;
        if (this.o != 1) goto L5;
        r3.e(R.drawable.ktv_singers_hot, R.drawable.ktv_singers_hot_white);
    L5:
        this.m.setOnTouchingLetterChangedListener(new a(this, r1));
    }

    private void y3(List<g> r5) {
        this.n.clear();
        int r0 = 0;
    L4:
        if (r0 >= r5.size()) goto L9;
        g r1 = r5.get(r0);
        if (r1.c() != 0) goto L8;
        this.n.put(r1.a().toUpperCase(), Integer.valueOf(r0));
    L8:
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setOnSelectSingerListener(com.yy.hiyo.ktvtool.list.musiclibrary.singers.a r2) {
        this.g.u(r2);
    }

    public void showError() {
        this.h.showError();
    }

    public void w3(f r3) {
        int r0 = this.o;
        if (r0 != 1) goto L6;
        List<g> r4 = r3.a();
    L15:
        if (r4 != null) goto L17;
    L20:
        this.h.showNoData();
        this.m.setVisibility(8);
        return;
    L17:
        if (r4.isEmpty() == true) goto L20;
        this.h.hideAllStatus();
        this.m.setVisibility(0);
        this.i.clear();
        this.i.addAll(r4);
        y3(r4);
        this.g.notifyDataSetChanged();
        return;
    L6:
        if (r0 != 2) goto L9;
        r4 = r3.c();
        goto L15
    L9:
        if (r0 != 3) goto L12;
        r4 = r3.d();
        goto L15
    L12:
        if (r0 != 4) goto L14;
        r4 = r3.b();
        goto L15
    L14:
        r4 = null;
        goto L15
    }

    public void z3(boolean r2) {
        AZSidebar r0 = this.m;
        if (r2 == false) goto L5;
        int r3 = 8;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 0;
        goto L6
    }
}
