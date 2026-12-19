package com.yy.hiyo.ktvtool.list.musiclibrary.singers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.yy.hiyo.ktvtool.base.bean.f;
import com.yy.hiyo.ktvtool.base.bean.g;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.ArrayList;
import java.util.Iterator;
import net.ihago.ktv.api.search.GetSingerRsp;
import net.ihago.ktv.api.search.Singer;
import net.ihago.ktv.api.search.SingerType;

/* JADX INFO: loaded from: classes8.dex */
public class KTVSingersPresenter extends BasePresenter implements c, com.yy.hiyo.ktvtool.list.musiclibrary.a {
    private ViewGroup a;
    private e b;
    private com.yy.hiyo.ktvtool.base.common.b c;
    private Context d;
    private com.yy.hiyo.ktvtool.list.musiclibrary.b f;
    private f g;

    class a implements com.yy.hiyo.ktvtool.base.callback.d<GetSingerRsp> {
        final /* synthetic */ KTVSingersPresenter a;

        a(KTVSingersPresenter r1) {
            this.a = r1;
        }

        public void a(@NonNull GetSingerRsp r15) {
            com.yy.base.featurelog.d.b("FTKTVRoomService", "fetch all singers onSelected", new Object[0]);
            ArrayList r1 = new ArrayList();
            ArrayList r2 = new ArrayList();
            ArrayList r3 = new ArrayList();
            ArrayList r4 = new ArrayList();
            ArrayList r5 = new ArrayList();
            if (r15.top_n.size() == 0) goto L9;
            r2.add(new g(0, "*", null));
            Iterator<Singer> r6 = r15.top_n.iterator();
        L6:
            if (r6.hasNext() == false) goto L9;
            r2.add(new g(1, "*", r6.next()));
        L9:
            if (r15.from_a_to_z.size() == 0) goto L12;
            r1.addAll(r15.from_a_to_z);
        L12:
            if (r15.not_a_to_z.size() == 0) goto L15;
            r1.addAll(r15.not_a_to_z);
        L15:
            if (r1.size() == 0) goto L41;
            Iterator r16 = r1.iterator();
            String r7 = "";
            String r8 = "";
            String r10 = "*";
            String r9 = r8;
        L18:
            if (r16.hasNext() == false) goto L41;
            Singer r11 = (Singer) r16.next();
            SingerType r12 = r11.singer_type;
            if (r12 != SingerType.kSingerTypeFemale) goto L26;
            if (r7.equals(r11.letter_of_first_char.toUpperCase()) == true) goto L24;
            r7 = r11.letter_of_first_char.toUpperCase();
            r3.add(new g(0, r7, null));
        L24:
            r3.add(new g(1, r7, r11));
        L38:
            if (r10.equals(r11.letter_of_first_char.toUpperCase()) == true) goto L40;
            r10 = r11.letter_of_first_char.toUpperCase();
            r2.add(new g(0, r10, null));
        L40:
            r2.add(new g(1, r10, r11));
            goto L18
        L26:
            if (r12 != SingerType.kSingerTypeMale) goto L32;
            if (r8.equals(r11.letter_of_first_char.toUpperCase()) == true) goto L30;
            r8 = r11.letter_of_first_char.toUpperCase();
            r4.add(new g(0, r8, null));
        L30:
            r4.add(new g(1, r8, r11));
            goto L38
        L32:
            if (r12 != SingerType.kSingerTypeBand) goto L38;
            if (r9.equals(r11.letter_of_first_char.toUpperCase()) == true) goto L36;
            r9 = r11.letter_of_first_char.toUpperCase();
            r5.add(new g(0, r9, null));
        L36:
            r5.add(new g(1, r9, r11));
        L41:
            KTVSingersPresenter.Ye(this.a, new f());
            KTVSingersPresenter.Xe(this.a).e(r2);
            KTVSingersPresenter.Xe(this.a).g(r3);
            KTVSingersPresenter.Xe(this.a).h(r4);
            KTVSingersPresenter.Xe(this.a).f(r5);
            if (KTVSingersPresenter.Ze(this.a) == null) goto L49;
            KTVSingersPresenter.Ze(this.a).z3(KTVSingersPresenter.Xe(this.a));
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r2, String r3) {
            com.yy.base.featurelog.d.b("FTKTVRoomService", "fetch all singers fail, code=%s", new Object[]{Integer.valueOf(r2)});
            if (KTVSingersPresenter.Ze(this.a) == null) goto L6;
            KTVSingersPresenter.Ze(this.a).showError();
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull GetSingerRsp r1) {
            a(r1);
        }
    }

    public KTVSingersPresenter(Context r1, com.yy.hiyo.ktvtool.base.common.b r2, ViewGroup r3) {
        this.d = r1;
        this.c = r2;
        this.a = r3;
    }

    static /* synthetic */ f Xe(KTVSingersPresenter r0) {
        return r0.g;
    }

    static /* synthetic */ f Ye(KTVSingersPresenter r0, f r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ e Ze(KTVSingersPresenter r0) {
        return r0.b;
    }

    private void af() {
        if (this.g == null) goto L8;
        com.yy.base.featurelog.d.b("FTKTVRoomService", "fetch all singers, data already fetched.", new Object[0]);
        e r0 = this.b;
        if (r0 == null) goto L10;
        r0.z3(this.g);
        return;
    L10:
        return;
    L8:
        com.yy.hiyo.ktvtool.service.c.n().k(this.c.g().getRoomId(), new a(this));
    }

    public void bf(com.yy.hiyo.ktvtool.list.musiclibrary.b r1) {
        this.f = r1;
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.a
    public void rb() {
        ViewGroup r0 = this.a;
        if (r0 == null) goto L8;
        e r1 = this.b;
        if (r1 == null) goto L9;
        r0.removeView(r1);
        this.b = null;
        return;
    L9:
        return;
    }

    public void showView() {
        e r0 = new e(this.d, this.c);
        this.b = r0;
        r0.setPresenter(this);
        this.b.setOnSelectSongListener(this.f);
        this.a.addView(this.b);
        af();
        com.yy.hiyo.ktvtool.report.a.R();
    }
}
