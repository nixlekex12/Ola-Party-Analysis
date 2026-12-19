package com.yy.im.ui.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.base.keyevent.OwnKeyEvent;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.weight.edit.FixEditTextView;
import com.yy.weight.indicator.CirclePageIndicator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class EmojiEmotionsView extends YYRelativeLayout {
    ViewPager a;
    CirclePageIndicator b;
    Context c;
    FixEditTextView d;
    int f;
    d g;
    f h;
    com.yy.im.module.room.adapter.b i;
    public View.OnClickListener j;

    @Retention(RetentionPolicy.SOURCE)
    public @interface EmojiType {
    }

    class a implements com.yy.im.module.room.adapter.b.InterfaceC2565b {
        final /* synthetic */ EmojiEmotionsView a;

        a(EmojiEmotionsView r1) {
            this.a = r1;
        }

        @Override // com.yy.im.module.room.adapter.b.InterfaceC2565b
        public void a(com.yy.im.module.room.data.a r2) {
            d r0 = this.a.g;
            if (r0 == null) goto L6;
            r0.e1(r2);
            return;
        }
    }

    class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ EmojiEmotionsView a;

        b(EmojiEmotionsView r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            com.yy.im.module.room.adapter.b r0 = this.a.i;
            if (r0 == null) goto L6;
            r0.e(r2);
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ EmojiEmotionsView a;

        c(EmojiEmotionsView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (r2.getTag() == null) goto L8;
            com.yy.im.module.room.data.a r3 = (com.yy.im.module.room.data.a) r2.getTag();
            d r0 = this.a.g;
            if (r0 == null) goto L9;
            r0.e1(r3);
            return;
        L9:
            return;
        }
    }

    public interface d {
        void e1(com.yy.im.module.room.data.a r1);
    }

    public class e implements AdapterView.OnItemClickListener {
        List<com.yy.hiyo.emotion.base.emoji.a> a;
        Activity b;
        final /* synthetic */ EmojiEmotionsView c;

        public e(EmojiEmotionsView r1, List<com.yy.hiyo.emotion.base.emoji.a> r2) {
            this.c = r1;
            this.a = r2;
            this.b = (Activity) r1.d.getContext();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> r1, View r2, int r3, long r4) {
            this.c.d.requestFocus();
            com.yy.hiyo.emotion.base.emoji.a r5 = this.a.get(r3);
            if (r5.b() != 0) goto L5;
            this.b.dispatchKeyEvent(new OwnKeyEvent(0, 67, false));
            this.b.dispatchKeyEvent(new OwnKeyEvent(1, 67, false));
            return;
        L5:
            int r6 = this.c.d.getSelectionStart();
            Editable r7 = this.c.d.getEditableText();
            SpannableString r8 = EmojiManager.INSTANCE.getNewEmojiImage(r5.a());
            if (r6 >= 0) goto L8;
        L11:
            r7.append(r8);
            return;
        L8:
            if (r6 >= r7.length()) goto L11;
            r7.insert(r6, r8);
        }
    }

    public interface f {
    }

    public EmojiEmotionsView(Context r1, FixEditTextView r2, int r3) {
        super(r1);
        this.j = new c(this);
        this.d = r2;
        this.f = r3;
        init();
    }

    private void S() {
        this.a = (ViewPager) findViewById(R.id.vp_msg_input_emoticon);
        this.b = (CirclePageIndicator) findViewById(R.id.page_indicator);
        int r0 = this.f;
        if (r0 != 0) goto L13;
        ArrayList r1 = new ArrayList();
        r1.addAll(EmojiManager.INSTANCE.getEmojiData());
        int r2 = (int) Math.ceil((r1.size() + 0.0f) / 20);
        ArrayList r3 = new ArrayList();
        int r5 = 0;
        int r6 = 0;
    L5:
        if (r5 >= r2) goto L11;
        List<com.yy.hiyo.emotion.base.emoji.a> r7 = new ArrayList();
        if (r5 != (r2 - 1)) goto L9;
        r7 = r1.subList(r6, r1.size());
    L10:
        r7.add(new com.yy.hiyo.emotion.base.emoji.a(0));
        GridView r8 = new GridView(this.c);
        r8.setSelector(new ColorDrawable(0));
        r8.setNumColumns(7);
        r8.setGravity(17);
        r8.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        com.yy.im.module.room.adapter.a r9 = new com.yy.im.module.room.adapter.a(this.c);
        r8.setAdapter(r9);
        r9.a(r7);
        r8.setOnItemClickListener(new e(this, r7));
        r3.add(r8);
        r5 = r5 + 1;
        goto L5
    L9:
        int r10 = (r5 + 1) * 20;
        r7.addAll(r1.subList(r5 * 20, r10));
        r6 = r10;
        goto L10
    L11:
        this.a.setAdapter(new com.yy.im.module.room.adapter.c(r3));
        this.b.setViewPager(this.a);
        return;
    L13:
        if (r0 != 1) goto L20;
        com.yy.im.module.room.adapter.b r4 = new com.yy.im.module.room.adapter.b(this.c, com.yy.im.module.room.data.b.d(), new a(this));
        this.i = r4;
        this.a.setAdapter(r4);
        this.b.setViewPager(this.a);
        this.a.addOnPageChangeListener(new b(this));
        return;
    }

    private void init() {
        this.c = getContext();
        LayoutInflater.from(getContext()).inflate(R.layout.layout_im_emotions, this, true);
        S();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.im.module.room.adapter.b r0 = this.i;
        if (r0 == null) goto L6;
        r0.f();
        return;
    }

    public void setCurrentItem(int r2) {
        if (this.a.getAdapter().getCount() > r2) goto L5;
        return;
    L5:
        if (this.a.getCurrentItem() == r2) goto L9;
        this.a.setCurrentItem(r2);
        return;
    }

    public void setEmojiEmotionCallback(d r1) {
        this.g = r1;
    }

    public void setOnDresupEmojiClickListener(f r1) {
        this.h = r1;
    }
}
