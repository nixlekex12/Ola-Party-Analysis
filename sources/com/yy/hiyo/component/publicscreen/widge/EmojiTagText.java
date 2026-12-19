package com.yy.hiyo.component.publicscreen.widge;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import net.ihago.room.api.bigemoji.ETabType;

/* JADX INFO: loaded from: classes5.dex */
public class EmojiTagText extends YYTextView {
    public EmojiTagText(Context r1, AttributeSet r2) {
        super(r1, r2);
        init();
    }

    public EmojiTagText(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        init();
    }

    private void init() {
        k.H(this);
        int r0 = w0.d(2.0f);
        setPadding(r0, 0, r0, 0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setTabType(int r4) {
        if (r4 != ETabType.ETabNoble.getValue()) goto L7;
        ViewGroup.LayoutParams r5 = getLayoutParams();
        r5.width = w0.d(48.0f);
        ViewGroup.LayoutParams r6 = getLayoutParams();
        r6.height = w0.d(16.0f);
        setPadding(0, 0, 0, 0);
        setVisibility(0);
        setText(R.string.short_tips_emoji_tag_nobel);
        setTextColor(-10865657);
        int r7 = R.drawable.icon_emoji_tag_noble;
    L5:
        setBackgroundResource(r7);
        return;
    L7:
        if (r4 != ETabType.ETabVIP.getValue()) goto L10;
        setVisibility(0);
        ViewGroup.LayoutParams r8 = getLayoutParams();
        r8.width = w0.d(33.0f);
        ViewGroup.LayoutParams r9 = getLayoutParams();
        r9.height = w0.d(16.0f);
        setPadding(0, 0, 0, 0);
        setText(R.string.short_tips_emoji_tag_vip);
        setTextColor(-14992270);
        r7 = R.drawable.icon_emoji_tag_vip;
        goto L5
    L10:
        if (r4 != ETabType.ETabTheme.getValue()) goto L12;
        getLayoutParams().width = -2;
        ViewGroup.LayoutParams r10 = getLayoutParams();
        r10.height = w0.d(12.0f);
        setPadding(w0.d(4.0f), 0, w0.d(4.0f), w0.d(1.0f));
        setVisibility(0);
        setText(R.string.short_chat_theme_room);
        setTextColor(-13369143);
        r7 = R.drawable.icon_emoji_tag_disco;
        goto L5
    L12:
        setVisibility(8);
    }
}
