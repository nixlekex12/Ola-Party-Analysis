package com.yy.hiyo.ktvtool.model.record;

import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.ktvtool.databinding.q;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class RecordCompleteDialog extends com.yy.framework.core.ui.dialog.frame.YYDialog.b implements View.OnClickListener, com.yy.appbase.service.audioplay.f, Serializable {

    @NotNull
    private final q binding;

    @NotNull
    private final Context mContext;

    @Nullable
    private KtvSectionInfo mKtvSectionInfo;

    @Nullable
    private a mListener;
    private int mMaxInput;
    private View mView;

    public interface a {
        void a(@NotNull String r1);

        void b();

        void c();

        void d();
    }

    public RecordCompleteDialog(@NotNull Context r6) {
        Intrinsics.checkNotNullParameter(r6, "mContext");
        super(r6, R.style.RecordCompleteDialog);
        this.mContext = r6;
        this.mMaxInput = 500;
        LayoutInflater r3 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        q r7 = q.c(r3, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(mContext,…CompleteBinding::inflate)");
        this.binding = r7;
        createView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = q.c(r8, null, false);
        goto L7
    }

    private final void createView() {
        YYLinearLayout r0 = this.binding.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        this.mView = r0;
        WindowManager.LayoutParams r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mView");
        r0 = null;
    L5:
        setContentView(r0);
        Window r2 = getWindow();
        if (r2 == null) goto L8;
        r1 = r2.getAttributes();
    L8:
        if (r1 == null) goto L11;
        r1.gravity = 80;
    L11:
        if (r1 == null) goto L14;
        r1.width = -1;
    L14:
        if (r1 == null) goto L17;
        r1.height = -2;
    L17:
        Window r3 = getWindow();
        if (r3 == null) goto L21;
        r3.setAttributes(r1);
    L21:
        Window r4 = getWindow();
        if (r4 == null) goto L24;
        r4.setWindowAnimations(R.style.bottom_dialog_anim);
    L24:
        setCanceledOnTouchOutside(false);
        this.binding.b.setOnClickListener(this);
        this.binding.j.setOnClickListener(this);
        this.binding.d.setOnClickListener(this);
        this.binding.l.setOnClickListener(this);
        this.binding.g.setOnClickListener(this);
        setOnDismissListener(new m(this));
        this.binding.i.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(this.mMaxInput)});
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.g.class)).mc(new n(this), true);
    }

    private static final void createView$lambda$0(RecordCompleteDialog r2, DialogInterface r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.service.audioplay.g r4 = r2.getAudioPlayerService();
        boolean r0 = true;
        if (r4 != null) goto L5;
    L7:
        r0 = false;
    L8:
        if (r0 == false) goto L12;
        com.yy.appbase.service.audioplay.g r5 = r2.getAudioPlayerService();
        if (r5 == null) goto L12;
        r5.release();
    L12:
        com.yy.appbase.service.audioplay.g r6 = r2.getAudioPlayerService();
        if (r6 == null) goto L16;
        r6.E9(r2);
        return;
    L16:
        return;
    L5:
        if (r4.isPlaying() != true) goto L7;
        goto L7
    }

    private static final void createView$lambda$1(RecordCompleteDialog r3, com.yy.hiyo.bbs.base.bean.b r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 == null) goto L5;
        int r5 = r4.l();
    L6:
        r3.mMaxInput = r5;
        YYEditText r6 = r3.binding.i;
        if (r6 == null) goto L11;
        r6.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(r3.mMaxInput)});
        return;
    L11:
        return;
    L5:
        r5 = 500;
        goto L6
    }

    private final com.yy.appbase.service.audioplay.g getAudioPlayerService() {
        c0 r0 = ServiceManagerProxy.c();
        if (r0 != null) goto L7;
        return null;
    L7:
        return (com.yy.appbase.service.audioplay.g) r0.U(com.yy.appbase.service.audioplay.g.class);
    }

    public static /* synthetic */ void p(RecordCompleteDialog r0, DialogInterface r1) {
        createView$lambda$0(r0, r1);
    }

    public static /* synthetic */ void r(RecordCompleteDialog r0, com.yy.hiyo.bbs.base.bean.b r1) {
        createView$lambda$1(r0, r1);
    }

    public final void initKtvView(@NotNull KtvSectionInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        this.mKtvSectionInfo = r3;
        this.binding.m.setText(r3.getMSongName());
        this.binding.k.setText(r3.getMOriginSinger());
        this.binding.j.getPaint().setFlags(8);
        this.binding.j.setText(x0.k(R.string.ktv_share_directly));
        com.yy.base.imageloader.g.R(this.binding.d, r3.getMCoverUrl() + x1.s(75), R.drawable.icon_ktv_complete_default_bg);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r5) {
        String r0 = null;
        if (r5 == null) goto L5;
        Integer r6 = Integer.valueOf(r5.getId());
    L7:
        if (r6 == null) goto L13;
        if (r6.intValue() != R.id.closeIv) goto L13;
        dismiss();
        return;
    L13:
        if (r6 == null) goto L26;
        if (r6.intValue() != R.id.shareTv) goto L26;
        a r7 = this.mListener;
        if (r7 == null) goto L74;
        Editable r1 = this.binding.i.getText();
        if (r1 == null) goto L23;
        String r2 = r1.toString();
        if (r2 == null) goto L23;
    L24:
        r7.a(r2);
        return;
    L23:
        r2 = "";
        goto L24
    L74:
        return;
    L26:
        if (r6 == null) goto L34;
        if (r6.intValue() != R.id.make_mv) goto L34;
        a r8 = this.mListener;
        if (r8 == null) goto L76;
        r8.c();
        return;
    L76:
        return;
    L34:
        if (r6 == null) goto L42;
        if (r6.intValue() != R.id.songBgIv) goto L42;
        this.binding.h.setImageResource(R.drawable.icon_ktv_works_play);
        a r9 = this.mListener;
        if (r9 == null) goto L78;
        r9.d();
        return;
    L78:
        return;
    L42:
        if (r6 != null) goto L45;
        return;
    L45:
        if (r6.intValue() != R.id.coverIv) goto L80;
        KtvSectionInfo r10 = this.mKtvSectionInfo;
        if (r10 == null) goto L49;
        String r11 = r10.getMAudioUrl();
    L51:
        if (r.e(r11) == false) goto L53;
        return;
    L53:
        a r12 = this.mListener;
        if (r12 == null) goto L56;
        r12.b();
    L56:
        com.yy.appbase.service.audioplay.g r13 = getAudioPlayerService();
        boolean r3 = false;
        if (r13 != null) goto L59;
    L61:
        com.yy.appbase.service.audioplay.g r14 = getAudioPlayerService();
        if (r3 == false) goto L66;
        if (r14 == null) goto L65;
        r14.pause();
    L65:
        this.binding.h.setImageResource(R.drawable.icon_ktv_works_play);
        return;
    L66:
        if (r14 == null) goto L71;
        KtvSectionInfo r4 = this.mKtvSectionInfo;
        if (r4 == null) goto L70;
        r0 = r4.getMAudioUrl();
    L70:
        r14.play(r0);
    L71:
        this.binding.h.setImageResource(R.drawable.icon_ktv_works_pause);
        return;
    L59:
        if (r13.P2() != 3) goto L61;
        r3 = true;
        goto L61
    L49:
        r11 = null;
        goto L51
    L80:
        return;
    L5:
        r6 = null;
        goto L7
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onDataCapture(@Nullable byte[] r1) {
        com.yy.appbase.service.audioplay.f.a.a(this, r1);
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onDurationChanged(int r1) {
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onPlayComplete() {
        this.binding.h.setImageResource(R.drawable.icon_ktv_works_play);
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onProgressChanged(int r1) {
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onStateChanged(int r1) {
    }

    public final void setRecordCompleteListener(@Nullable a r1) {
        this.mListener = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        this.binding.j.setClickable(true);
        com.yy.appbase.service.audioplay.g r0 = getAudioPlayerService();
        if (r0 == null) goto L5;
        r0.S8(this);
    L5:
        super.show();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033151").p("function_id", "record_finish_pop_show"));
    }

    public final void showUploading(boolean r2) {
        if (r2 == false) goto L4;
        this.binding.j.setText(x0.k(R.string.btn_ktv_record_complete_publish_bbs));
        this.binding.j.setBackgroundResource(R.drawable.bg_cccccc_3);
        YYTextView r3 = this.binding.j;
        boolean r0 = false;
    L5:
        r3.setClickable(r0);
        return;
    L4:
        this.binding.j.setText(x0.k(R.string.btn_ktv_record_complete_share));
        this.binding.j.setBackgroundResource(R.drawable.shape_ffc102_24);
        r3 = this.binding.j;
        r0 = true;
        goto L5
    }
}
