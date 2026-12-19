package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.game.base.streakwin.StreakWinData;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class WinningStreakNoticeHolder extends ChatBaseHolder {
    private TextView tvContent;
    private TextView tvCount;
    private TextView tvTime;

    class a extends BaseItemBinder<com.yy.im.model.a, WinningStreakNoticeHolder> {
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
        protected WinningStreakNoticeHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new WinningStreakNoticeHolder(r4.inflate(R.layout.layout_item_im_winning_streak_notice, r5, false), this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ WinningStreakNoticeHolder b;

        class a implements Runnable {
            final /* synthetic */ StreakWinData a;
            final /* synthetic */ b b;

            a(b r1, StreakWinData r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a != null) goto L5;
                return;
            L5:
                if (WinningStreakNoticeHolder.access$000(this.b.b) == null) goto L9;
                WinningStreakNoticeHolder.access$000(this.b.b).setText(String.valueOf(this.a.getCount()));
                return;
            }
        }

        b(WinningStreakNoticeHolder r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.taskexecutor.u.W(new a(this, (StreakWinData) com.yy.base.utils.json.a.j(this.a, StreakWinData.class)));
        }
    }

    public WinningStreakNoticeHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.tvCount = (TextView) r1.findViewById(R.id.streak_count);
        this.tvContent = (TextView) r1.findViewById(R.id.tv_content);
        this.tvTime = (TextView) r1.findViewById(R.id.tv_time);
        r1.findViewById(R.id.ctyt_win_notice_root).setBackgroundResource(R.color.grey_f3f3f3);
    }

    static /* synthetic */ TextView access$000(WinningStreakNoticeHolder r0) {
        return r0.tvCount;
    }

    public static BaseItemBinder<com.yy.im.model.a, WinningStreakNoticeHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r3) {
        super.setData(r3);
        setFormatTimeInfo(this.tvTime, r3);
        this.tvContent.setText(r3.a.getContent());
        com.yy.base.taskexecutor.u.q(new b(this, r3.a.getReserve1()));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
