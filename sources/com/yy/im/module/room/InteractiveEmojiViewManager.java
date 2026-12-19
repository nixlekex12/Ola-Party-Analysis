package com.yy.im.module.room;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes9.dex */
public final enum InteractiveEmojiViewManager extends Enum<InteractiveEmojiViewManager> {
    private static final /* synthetic */ InteractiveEmojiViewManager[] $VALUES = null;
    public static final InteractiveEmojiViewManager INSTANCE = null;
    private e mConsumer;
    private Queue<com.yy.im.module.room.data.a> mDataList;
    private View mInteractiveEmojiView;
    private f mProducer;
    private ViewGroup mRootView;
    private SVGAImageView svgaImageView;

    class a implements Runnable {
        final /* synthetic */ InteractiveEmojiViewManager a;

        a(InteractiveEmojiViewManager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            InteractiveEmojiViewManager.access$000(this.a);
            com.yy.im.module.room.data.a r0 = InteractiveEmojiViewManager.access$100(this.a).e();
            if (r0 == null) goto L6;
            InteractiveEmojiViewManager.access$200(this.a, r0);
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ InteractiveEmojiViewManager a;

        b(InteractiveEmojiViewManager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            InteractiveEmojiViewManager.access$000(this.a);
        }
    }

    class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ InteractiveEmojiViewManager a;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InteractiveEmojiViewManager.access$600(this.a.a) == null) goto L10;
                if (InteractiveEmojiViewManager.access$600(this.a.a).getParent() == null) goto L10;
                if ((InteractiveEmojiViewManager.access$600(this.a.a).getParent() instanceof ViewGroup) == false) goto L10;
                ((ViewGroup) InteractiveEmojiViewManager.access$600(this.a.a).getParent()).removeView(InteractiveEmojiViewManager.access$600(this.a.a));
            L10:
                if (InteractiveEmojiViewManager.access$500(this.a.a) != null) goto L12;
                return;
            L12:
                if (InteractiveEmojiViewManager.access$600(this.a.a) != null) goto L14;
                return;
            L14:
                if (InteractiveEmojiViewManager.access$400(this.a.a) == null) goto L19;
                InteractiveEmojiViewManager.access$500(this.a.a).addView(InteractiveEmojiViewManager.access$600(this.a.a));
                InteractiveEmojiViewManager.access$400(this.a.a).A();
                return;
            }
        }

        c(InteractiveEmojiViewManager r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
            if (InteractiveEmojiViewManager.access$100(this.a) == null) goto L6;
            e.b(InteractiveEmojiViewManager.access$100(this.a));
            return;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(com.opensource.svgaplayer.z r1) {
            if (InteractiveEmojiViewManager.access$400(this.a) == null) goto L8;
            if (InteractiveEmojiViewManager.access$500(this.a) == null) goto L8;
            com.yy.base.taskexecutor.u.W(new a(this));
            return;
        L8:
            if (InteractiveEmojiViewManager.access$100(this.a) == null) goto L12;
            e.b(InteractiveEmojiViewManager.access$100(this.a));
            return;
        }
    }

    class d implements com.opensource.svgaplayer.e {
        final /* synthetic */ InteractiveEmojiViewManager a;

        d(InteractiveEmojiViewManager r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            if (InteractiveEmojiViewManager.access$100(this.a) == null) goto L6;
            e.b(InteractiveEmojiViewManager.access$100(this.a));
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    private class e {
        private Queue<com.yy.im.module.room.data.a> a;
        private com.yy.im.module.room.data.a b;
        private Runnable c;
        private Runnable d;
        final /* synthetic */ InteractiveEmojiViewManager e;

        e(InteractiveEmojiViewManager r1, Queue<com.yy.im.module.room.data.a> r2) {
            this.e = r1;
            this.a = r2;
        }

        static /* synthetic */ void a(e r0) {
            r0.c();
        }

        static /* synthetic */ void b(e r0) {
            r0.d();
        }

        private void c() {
            Object[] r1 = new Object[1];
            if (this.b == null) goto L5;
            boolean r2 = true;
        L6:
            r1[0] = Boolean.valueOf(r2);
            com.yy.base.logger.m.l("EmojiViewManager", "beginConsume isRunning %b", r1);
            if (this.b != null) goto L14;
            com.yy.im.module.room.data.a r3 = this.a.poll();
            this.b = r3;
            com.yy.base.logger.m.l("EmojiViewManager", "beginConsume poll %s", new Object[]{r3});
            if (this.b == null) goto L14;
            Runnable r0 = this.d;
            if (r0 == null) goto L14;
            r0.run();
        L14:
            if (this.b != null) goto L17;
            d();
            return;
        L17:
            return;
        L5:
            r2 = false;
            goto L6
        }

        private void d() {
            com.yy.base.logger.m.l("EmojiViewManager", "endConsume %s", new Object[]{this.b});
            this.b = null;
            if (com.yy.base.utils.r.f(this.a) == false) goto L7;
            Runnable r0 = this.c;
            if (r0 == null) goto L7;
            r0.run();
            return;
        L7:
            f();
        }

        private void f() {
            c();
        }

        @Nullable
        public com.yy.im.module.room.data.a e() {
            return this.b;
        }

        public void g(Runnable r1) {
            this.c = r1;
        }

        public void h(Runnable r1) {
            this.d = r1;
        }
    }

    private class f {
        private Queue<com.yy.im.module.room.data.a> a;
        final /* synthetic */ InteractiveEmojiViewManager b;

        f(InteractiveEmojiViewManager r1, Queue<com.yy.im.module.room.data.a> r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(com.yy.im.module.room.data.a r4) {
            com.yy.base.logger.m.l("EmojiViewManager", "product %s", new Object[]{r4});
            this.a.add(r4);
        }
    }

    static {
        InteractiveEmojiViewManager r0 = new InteractiveEmojiViewManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new InteractiveEmojiViewManager[]{r0};
    }

    private InteractiveEmojiViewManager(String r1, int r2) {
        super(r1, r2);
        ArrayDeque r3 = new ArrayDeque(1);
        this.mDataList = r3;
        this.mProducer = new f(this, r3);
        e r4 = new e(this, this.mDataList);
        this.mConsumer = r4;
        r4.h(new a(this));
        this.mConsumer.g(new b(this));
    }

    static /* synthetic */ void access$000(InteractiveEmojiViewManager r0) {
        r0.removeEmojiView();
    }

    static /* synthetic */ e access$100(InteractiveEmojiViewManager r0) {
        return r0.mConsumer;
    }

    static /* synthetic */ void access$200(InteractiveEmojiViewManager r0, com.yy.im.module.room.data.a r1) {
        r0.requestSvga(r1);
    }

    static /* synthetic */ SVGAImageView access$400(InteractiveEmojiViewManager r0) {
        return r0.svgaImageView;
    }

    static /* synthetic */ ViewGroup access$500(InteractiveEmojiViewManager r0) {
        return r0.mRootView;
    }

    static /* synthetic */ View access$600(InteractiveEmojiViewManager r0) {
        return r0.mInteractiveEmojiView;
    }

    private void addInteractiveEmojiView(ViewGroup r4) {
        if (this.mInteractiveEmojiView != null) goto L5;
    L6:
        View r5 = LayoutInflater.from(r4.getContext()).inflate(R.layout.im_interactive_emoji_full, null, false);
        this.mInteractiveEmojiView = r5;
        r5.setVisibility(0);
        this.mInteractiveEmojiView.setClickable(true);
        SVGAImageView r6 = (SVGAImageView) this.mInteractiveEmojiView.findViewById(R.id.svga_iv);
        this.svgaImageView = r6;
        r6.setCallback(new d(this));
        return;
    L5:
        if (this.svgaImageView == null) goto L6;
    }

    private void removeEmojiView() {
        View r0 = this.mInteractiveEmojiView;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L9;
        ((ViewGroup) this.mInteractiveEmojiView.getParent()).removeView(this.mInteractiveEmojiView);
        return;
    }

    private void requestSvga(com.yy.im.module.room.data.a r4) {
        com.yy.hiyo.dyres.inner.d r5 = com.yy.im.module.room.data.b.b(r4);
        if (r5 == null) goto L8;
        SVGAImageView r0 = this.svgaImageView;
        if (r0 == null) goto L9;
        DyResLoader.a.k(r0, r5, new c(this));
        return;
    L9:
        return;
    }

    public static InteractiveEmojiViewManager valueOf(String r1) {
        return (InteractiveEmojiViewManager) Enum.valueOf(InteractiveEmojiViewManager.class, r1);
    }

    public static InteractiveEmojiViewManager[] values() {
        return (InteractiveEmojiViewManager[]) $VALUES.clone();
    }

    public void release() {
        this.mRootView = null;
        this.svgaImageView = null;
        this.mInteractiveEmojiView = null;
    }

    public void showView(ViewGroup r2, com.yy.im.module.room.data.a r3) {
        if (r3 == null) goto L8;
        if (r2 == null) goto L9;
        this.mProducer.a(r3);
        this.mRootView = r2;
        addInteractiveEmojiView(r2);
        e r4 = this.mConsumer;
        if (r4 == null) goto L10;
        e.a(r4);
        return;
    L10:
        return;
    L9:
        return;
    }
}
