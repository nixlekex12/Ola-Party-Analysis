package com.yy.hiyo.bbs.bussiness.publish.mention;

import android.os.Message;
import android.view.View;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.callback.m;
import com.yy.hiyo.im.base.f;
import com.yy.yylite.commonbase.hiido.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends k implements f, a {
    private int a;
    private int b;

    @Nullable
    private BasePostInfo c;

    @NotNull
    private CharSequence d;

    @Nullable
    private HashMap<Integer, m> f;

    @Nullable
    private PublishMentionWindow g;

    public c(@Nullable com.yy.framework.core.m r1) {
        super(r1);
        this.a = 1;
        this.d = "";
        this.f = new HashMap();
    }

    private final void hideWindow() {
        this.mWindowMgr.p(false, this.g);
        this.g = null;
    }

    private final void showWindow() {
        PublishMentionWindow r0 = new PublishMentionWindow(this.mContext, this, this, this);
        this.g = r0;
        this.mWindowMgr.r(r0, false);
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.mention.a
    public void C4() {
        PublishMentionWindow r0 = this.g;
        if (r0 == null) goto L5;
        r0.Ac();
    L5:
        hideWindow();
        if (this.b == 1) goto L13;
        HashMap<Integer, m> r1 = this.f;
        if (r1 == null) goto L19;
        Iterator<Map.Entry<Integer, m>> r2 = r1.entrySet().iterator();
    L11:
        if (r2.hasNext() == false) goto L19;
        r2.next().getValue().onBbsMentionAllFetch(this.a, 2, this.b, this.c, this.d);
    L19:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "send_post_pg_at_all_fans"));
        return;
    L13:
        HashMap<Integer, m> r3 = this.f;
        if (r3 == null) goto L19;
        Iterator<Map.Entry<Integer, m>> r4 = r3.entrySet().iterator();
    L17:
        if (r4.hasNext() == false) goto L19;
        r4.next().getValue().onMentionAllFetch(this.a, 2);
        goto L17
    }

    @Override // com.yy.hiyo.im.base.f
    public void Cu(@Nullable View r2) {
        HashMap<Integer, m> r3 = this.f;
        if (r3 == null) goto L8;
        Iterator<Map.Entry<Integer, m>> r4 = r3.entrySet().iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        r4.next().getValue().onBack();
    L8:
        hideWindow();
    }

    @Override // com.yy.hiyo.im.base.f
    public void Ud(@Nullable View r1) {
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r10) {
        super.handleMessage(r10);
        boolean r0 = true;
        int r1 = 0;
        if (r10 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L10;
        if (r10 != null) goto L43;
    L45:
        r0 = false;
    L46:
        if (r0 == false) goto L50;
        hideWindow();
        return;
    L50:
        return;
    L43:
        if (r10.what != com.yy.appbase.a.C0726a.m) goto L45;
    L10:
        if (r10.getData() == null) goto L40;
        int r3 = r10.getData().getInt("pg_source");
        String r4 = r10.getData().getString("token");
        String r5 = r10.getData().getString("tagId");
        String r6 = r10.getData().getString("postId");
        if (r10.getData().containsKey("at_source") == false) goto L17;
        r1 = r10.getData().getInt("at_source");
        if (r1 != 1) goto L17;
        this.b = 1;
    L17:
        if (r10.getData().containsKey("at_from") == false) goto L20;
        this.a = r10.getData().getInt("at_from");
    L20:
        if (r10.getData().containsKey("at_callback") == false) goto L27;
        Serializable r7 = r10.getData().getSerializable("at_callback");
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.callback.IMentionDataListener");
        m r8 = (m) r7;
        if (r1 == 0) goto L27;
        HashMap<Integer, m> r9 = this.f;
        if (r9 == null) goto L27;
        m r11 = r9.put(Integer.valueOf(r1), r8);
    L27:
        if (r10.getData().containsKey("input_show_from") == false) goto L30;
        this.b = r10.getData().getInt("input_show_from");
    L30:
        if (r10.getData().containsKey("postInfo") == false) goto L35;
        if (r10.getData().getSerializable("postInfo") == null) goto L35;
        Serializable r12 = r10.getData().getSerializable("postInfo");
        Intrinsics.f(r12, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo");
        this.c = (BasePostInfo) r12;
    L35:
        if (r10.getData().containsKey("replyContent") == true) goto L37;
    L39:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "at_function_touch").p("tagid", r5).p("post_id", r6).p("token", r4).p("post_pg_source", String.valueOf(r3)).p("at_type", String.valueOf(this.b)));
        goto L40
    L37:
        if (r10.getData().getCharSequence("replyContent") == null) goto L39;
        CharSequence r13 = r10.getData().getCharSequence("replyContent");
        Intrinsics.e(r13);
        this.d = r13;
    L40:
        showWindow();
        return;
    L5:
        if (r10.what != com.yy.appbase.a.C0726a.l) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.mention.a
    public void ig(long r11, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r13, "nick");
        hideWindow();
        if (this.b == 1) goto L10;
        HashMap<Integer, m> r0 = this.f;
        if (r0 == null) goto L16;
        Iterator<Map.Entry<Integer, m>> r1 = r0.entrySet().iterator();
    L8:
        if (r1.hasNext() == false) goto L20;
        r1.next().getValue().onBbsMentionDataFetch(r11, r13, this.a, this.b, this.c, this.d);
        goto L8
    L20:
        return;
    L16:
        return;
    L10:
        HashMap<Integer, m> r2 = this.f;
        if (r2 == null) goto L19;
        Iterator<Map.Entry<Integer, m>> r3 = r2.entrySet().iterator();
    L14:
        if (r3.hasNext() == false) goto L21;
        r3.next().getValue().onMentionDataFetch(r11, r13, this.a);
        goto L14
    L21:
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        HashMap<Integer, m> r0 = this.f;
        if (r0 == null) goto L9;
        Iterator<Map.Entry<Integer, m>> r1 = r0.entrySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L9;
        r1.next().getValue().onBack();
    L9:
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        com.yy.hiyo.bbs.bussiness.publish.mention.util.a.a();
        if (Intrinsics.c(this.g, r2) == false) goto L6;
        this.g = null;
        return;
    }
}
