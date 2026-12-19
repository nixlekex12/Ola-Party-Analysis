package com.yy.hiyo.record.common.mtv.musiclib.singer;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Constraints;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.ArrayList;
import java.util.Iterator;
import net.ihago.ktv.api.search.GetSingerRsp;
import net.ihago.ktv.api.search.Singer;
import net.ihago.ktv.api.search.SingerType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class MusicLibSingersPresenter extends BasePresenter implements c {
    private ViewGroup a;
    private e b;
    private com.yy.hiyo.record.common.mtv.musiclib.data.a c;
    private Context d;
    private com.yy.hiyo.record.common.mtv.musiclib.data.bean.a f;

    class a implements com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<GetSingerRsp> {
        final /* synthetic */ MusicLibSingersPresenter a;

        a(MusicLibSingersPresenter r1) {
            this.a = r1;
        }

        public void a(@NonNull GetSingerRsp r15) {
            m.l("KTVSingersPresenter", "fetch all singers onSelected", new Object[0]);
            ArrayList r1 = new ArrayList();
            ArrayList r2 = new ArrayList();
            ArrayList r3 = new ArrayList();
            ArrayList r4 = new ArrayList();
            ArrayList r5 = new ArrayList();
            if (r15.top_n.size() == 0) goto L9;
            r2.add(new com.yy.hiyo.record.common.mtv.musiclib.data.bean.b(0, "*", null));
            Iterator<Singer> r6 = r15.top_n.iterator();
        L6:
            if (r6.hasNext() == false) goto L9;
            r2.add(new com.yy.hiyo.record.common.mtv.musiclib.data.bean.b(1, "*", r6.next()));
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
            r3.add(new com.yy.hiyo.record.common.mtv.musiclib.data.bean.b(0, r7, null));
        L24:
            r3.add(new com.yy.hiyo.record.common.mtv.musiclib.data.bean.b(1, r7, r11));
        L38:
            if (r10.equals(r11.letter_of_first_char.toUpperCase()) == true) goto L40;
            r10 = r11.letter_of_first_char.toUpperCase();
            r2.add(new com.yy.hiyo.record.common.mtv.musiclib.data.bean.b(0, r10, null));
        L40:
            r2.add(new com.yy.hiyo.record.common.mtv.musiclib.data.bean.b(1, r10, r11));
            goto L18
        L26:
            if (r12 != SingerType.kSingerTypeMale) goto L32;
            if (r8.equals(r11.letter_of_first_char.toUpperCase()) == true) goto L30;
            r8 = r11.letter_of_first_char.toUpperCase();
            r4.add(new com.yy.hiyo.record.common.mtv.musiclib.data.bean.b(0, r8, null));
        L30:
            r4.add(new com.yy.hiyo.record.common.mtv.musiclib.data.bean.b(1, r8, r11));
            goto L38
        L32:
            if (r12 != SingerType.kSingerTypeBand) goto L38;
            if (r9.equals(r11.letter_of_first_char.toUpperCase()) == true) goto L36;
            r9 = r11.letter_of_first_char.toUpperCase();
            r5.add(new com.yy.hiyo.record.common.mtv.musiclib.data.bean.b(0, r9, null));
        L36:
            r5.add(new com.yy.hiyo.record.common.mtv.musiclib.data.bean.b(1, r9, r11));
        L41:
            MusicLibSingersPresenter.Ye(this.a, new com.yy.hiyo.record.common.mtv.musiclib.data.bean.a());
            MusicLibSingersPresenter.Xe(this.a).e(r2);
            MusicLibSingersPresenter.Xe(this.a).g(r3);
            MusicLibSingersPresenter.Xe(this.a).h(r4);
            MusicLibSingersPresenter.Xe(this.a).f(r5);
            if (MusicLibSingersPresenter.Ze(this.a) == null) goto L49;
            MusicLibSingersPresenter.Ze(this.a).u3(MusicLibSingersPresenter.Xe(this.a));
            return;
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public void onError(int r2, String r3) {
            m.l("KTVSingersPresenter", "fetch all singers fail, code=%s", new Object[]{Integer.valueOf(r2)});
            if (MusicLibSingersPresenter.Ze(this.a) == null) goto L6;
            MusicLibSingersPresenter.Ze(this.a).showError();
            return;
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull GetSingerRsp r1) {
            a(r1);
        }
    }

    public MusicLibSingersPresenter(Context r1, com.yy.hiyo.record.common.mtv.musiclib.data.a r2) {
        this.d = r1;
        this.c = r2;
    }

    static /* synthetic */ com.yy.hiyo.record.common.mtv.musiclib.data.bean.a Xe(MusicLibSingersPresenter r0) {
        return r0.f;
    }

    static /* synthetic */ com.yy.hiyo.record.common.mtv.musiclib.data.bean.a Ye(MusicLibSingersPresenter r0, com.yy.hiyo.record.common.mtv.musiclib.data.bean.a r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ e Ze(MusicLibSingersPresenter r0) {
        return r0.b;
    }

    private void af() {
        if (this.f == null) goto L8;
        m.l("KTVSingersPresenter", "fetch all singers, data already fetched.", new Object[0]);
        e r0 = this.b;
        if (r0 == null) goto L10;
        r0.u3(this.f);
        return;
    L10:
        return;
    L8:
        com.yy.hiyo.record.common.mtv.musiclib.data.d.a.e("", new a(this));
    }

    private void bf(View r3) {
        StatusBarManager.INSTANCE.addTopPadding((Activity) this.d, r3);
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.panel.a
    public void G8(@NotNull ViewGroup r3, @NotNull com.yy.hiyo.record.common.mtv.musiclib.a r4, @NotNull com.yy.hiyo.record.common.mtv.musiclib.panel.c r5) {
        this.a = r3;
        e r6 = new e(this.d, this.c);
        this.b = r6;
        r6.setPresenter(this);
        this.b.setPanelUICallBack(r5);
        this.b.setOnSelectSongListener(r4);
        Constraints.LayoutParams r7 = new Constraints.LayoutParams(-1, -1);
        this.a.addView(this.b, r7);
        bf(this.b);
        af();
    }
}
