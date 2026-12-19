package com.yy.hiyo.channel.component.voicefilter;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.VoiceFilterConfig;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.VoiceFilterData;
import com.yy.weight.image.CircleImageView;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes7.dex */
public class c extends YYRelativeLayout {
    private j a;
    private com.yy.base.event.kvo.helper.a b;
    private YYTextView c;
    private View d;
    private CircleImageView f;
    private View g;
    private VoiceFilterConfig.VoiceFilterConfigData.VoiceFilterConfigItem h;
    private VoiceFilterPresenter i;
    private b j;
    private int k;

    class a implements View.OnClickListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            c.V(this.a).getChannel().f3().Ic(c.U(this.a).id);
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "change_sound_click").p("room_id", c.V(this.a).e()).p("gid", c.V(this.a).getChannel().R2().yf().getId()).p("change_sound_mode", String.valueOf(c.U(this.a).id)));
            if (c.W(this.a) == null) goto L6;
            int[] r6 = new int[2];
            this.a.getLocationInWindow(r6);
            c.W(this.a).a(c.U(this.a).id, r6[0], r6[1], c.X(this.a));
            return;
        }
    }

    public interface b {
        void a(int r1, int r2, int r3, int r4);
    }

    public c(Context r1, VoiceFilterPresenter r2, b r3) {
        super(r1);
        this.a = u.k();
        this.b = new com.yy.base.event.kvo.helper.a(this);
        this.i = r2;
        this.j = r3;
        init();
    }

    public static /* synthetic */ void S(c r0) {
        r0.Z();
    }

    public static /* synthetic */ void T(c r0) {
        r0.b0();
    }

    static /* synthetic */ VoiceFilterConfig.VoiceFilterConfigData.VoiceFilterConfigItem U(c r0) {
        return r0.h;
    }

    static /* synthetic */ VoiceFilterPresenter V(c r0) {
        return r0.i;
    }

    static /* synthetic */ b W(c r0) {
        return r0.j;
    }

    static /* synthetic */ int X(c r0) {
        return r0.k;
    }

    private void Y() {
        this.a.execute(new com.yy.hiyo.channel.component.voicefilter.a(this), 0);
    }

    private /* synthetic */ void Z() {
        this.b.d(this.i.getChannel().f3().a());
    }

    private /* synthetic */ void b0() {
        this.b.a();
    }

    private void c0() {
        this.a.execute(new com.yy.hiyo.channel.component.voicefilter.b(this), 0);
    }

    private void init() {
        View.inflate(getContext(), R.layout.layout_voice_filter_item, this);
        this.d = findViewById(R.id.lvfi_border);
        this.c = (YYTextView) findViewById(R.id.lvfi_name);
        this.f = (CircleImageView) findViewById(R.id.lvfi_logo);
        this.g = findViewById(R.id.lvfi_bg);
        setOnClickListener(new a(this));
    }

    public void d0(int r2, VoiceFilterConfig.VoiceFilterConfigData.VoiceFilterConfigItem r3) {
        this.k = r2;
        this.h = r3;
        this.c.setText(r3.name);
        com.yy.base.imageloader.g.Q(this.f, r3.url);
        Y();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.h == null) goto L6;
        Y();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c0();
    }

    @KvoMethodAnnotation(name = "currentChannelMode", sourceClass = VoiceFilterData.class, thread = 1)
    public void onModeChanged(com.yy.base.event.kvo.b r3) {
        if (isAttachToWindow() == true) goto L6;
        return;
    L6:
        if (((Integer) r3.n(1)).intValue() != 1) goto L8;
        this.c.setTextColor(getResources().getColorStateList(R.color.selector_voice_filter_item_base_text_color));
        View r4 = this.g;
        int r0 = R.drawable.shape_voice_filter_item_bg_base;
    L9:
        r4.setBackgroundResource(r0);
        return;
    L8:
        this.c.setTextColor(getResources().getColorStateList(R.color.selector_voice_filter_item_text_black));
        r4 = this.g;
        r0 = R.drawable.shape_voice_filter_item_bg;
        goto L9
    }

    @KvoMethodAnnotation(name = "currentVoiceFilterId", sourceClass = VoiceFilterData.class, thread = 1)
    public void onSelectedChanged(com.yy.base.event.kvo.b r4) {
        if (isAttachToWindow() == true) goto L5;
        return;
    L5:
        int r0 = 0;
        int r5 = ((Integer) r4.n(0)).intValue();
        if (r5 != this.h.id) goto L8;
        boolean r1 = true;
    L9:
        setSelected(r1);
        View r2 = this.d;
        if (r5 == this.h.id) goto L13;
        r0 = 8;
    L13:
        r2.setVisibility(r0);
        if (r5 != this.h.id) goto L16;
        YYTextView r6 = this.c;
        Typeface r3 = Typeface.DEFAULT_BOLD;
    L17:
        r6.setTypeface(r3);
        return;
    L16:
        r6 = this.c;
        r3 = Typeface.DEFAULT;
        goto L17
    L8:
        r1 = false;
        goto L9
    }
}
