package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatOutOfLineHolder extends ChatBaseHolder {
    private YYTextView mBlockBtn;
    private com.yy.im.model.a mMessageData;
    private YYTextView mNoMoreNoticeText;
    private int mPosition;
    private YYTextView mReportBtn;
    private ConstraintLayout mRootView;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatOutOfLineHolder> {
        final /* synthetic */ com.yy.hiyo.mvp.base.h b;

        a(com.yy.hiyo.mvp.base.h r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected ChatOutOfLineHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatOutOfLineHolder(r4.inflate(R.layout.im_item_out_of_line, r5, false), this.b);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ ChatOutOfLineHolder a;

        b(ChatOutOfLineHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (this.a.getEventCallback() == null) goto L6;
            this.a.getEventCallback().l();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ ChatOutOfLineHolder a;

        c(ChatOutOfLineHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (this.a.getEventCallback() == null) goto L6;
            this.a.getEventCallback().x(ChatOutOfLineHolder.access$000(this.a), ChatOutOfLineHolder.access$100(this.a));
            return;
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ ChatOutOfLineHolder a;

        d(ChatOutOfLineHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (this.a.getEventCallback() == null) goto L6;
            this.a.getEventCallback().w();
            return;
        }
    }

    public ChatOutOfLineHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        initView();
    }

    static /* synthetic */ com.yy.im.model.a access$000(ChatOutOfLineHolder r0) {
        return r0.mMessageData;
    }

    static /* synthetic */ int access$100(ChatOutOfLineHolder r0) {
        return r0.mPosition;
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatOutOfLineHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    private void initView() {
        this.mBlockBtn = (YYTextView) this.itemView.findViewById(R.id.block_btn);
        this.mReportBtn = (YYTextView) this.itemView.findViewById(R.id.report_btn);
        this.mNoMoreNoticeText = (YYTextView) this.itemView.findViewById(R.id.no_more_notice);
        ConstraintLayout r0 = (ConstraintLayout) this.itemView.findViewById(R.id.outOfLineRoot);
        this.mRootView = r0;
        r0.setBackgroundResource(com.yy.im.l.a.e());
        YYTextView r1 = this.mNoMoreNoticeText;
        r1.setPaintFlags(r1.getPaintFlags() | 8);
        this.mBlockBtn.setOnClickListener(new b(this));
        this.mReportBtn.setOnClickListener(new c(this));
        this.mNoMoreNoticeText.setOnClickListener(new d(this));
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r1) {
        super.setData(r1);
        this.mMessageData = r1;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
