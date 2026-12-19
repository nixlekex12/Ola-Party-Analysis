package com.yy.hiyo.channel.component.channellist.ui;

import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.channel.component.channellist.content.viewmodel.LiveDataViewModel;
import com.yy.hiyo.channel.module.endpage.viewmodel.StarModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetEndPageRes;
import net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmRes;
import net.ihago.money.api.starry.GetTaskInfoReq;
import net.ihago.money.api.starry.GetTaskInfoRes;
import net.ihago.money.api.starry.NobleConfInfo;
import net.ihago.money.api.starry.NobleTaskData;
import net.ihago.money.api.starry.TaskConfig;
import net.ihago.money.api.starry.TaskProgressInfo;
import net.ihago.money.api.starry.TaskStatus;
import net.ihago.money.api.starry.TaskType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class u {

    public static final class a implements androidx.lifecycle.u<GetShowAnchorCurrentLiveCharmRes> {
        final /* synthetic */ LiveDataViewModel a;
        final /* synthetic */ kotlin.jvm.functions.q<List<TaskStatus>, Map<Integer, TaskConfig>, NobleConfInfo, NobleTaskData, String, Long, Unit> b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.channellist.ui.u$a$a, reason: collision with other inner class name */
        public static final class C1276a implements androidx.lifecycle.u<GetEndPageRes> {
            final /* synthetic */ LiveDataViewModel a;
            final /* synthetic */ kotlin.jvm.functions.q<List<TaskStatus>, Map<Integer, TaskConfig>, NobleConfInfo, NobleTaskData, String, Long, Unit> b;
            final /* synthetic */ GetShowAnchorCurrentLiveCharmRes c;

            /* JADX WARN: Multi-variable type inference failed */
            C1276a(LiveDataViewModel r1, kotlin.jvm.functions.q<? super List<TaskStatus>, ? super Map<Integer, TaskConfig>, ? super NobleConfInfo, ? super NobleTaskData, ? super String, ? super Long, Unit> r2, GetShowAnchorCurrentLiveCharmRes r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            public void a(@Nullable GetEndPageRes r12) {
                this.a.af().o(this);
                kotlin.jvm.functions.q<List<TaskStatus>, Map<Integer, TaskConfig>, NobleConfInfo, NobleTaskData, String, Long, Unit> r1 = this.b;
                TaskStatus[] r0 = new TaskStatus[3];
                TaskStatus.Builder r2 = new TaskStatus.Builder().type(Integer.valueOf(TaskType.TASK_RECEIVE_GIFT.getValue()));
                GetShowAnchorCurrentLiveCharmRes r3 = this.c;
                Integer r4 = null;
                if (r3 == null) goto L5;
                Long r5 = r3.charm;
            L6:
                TaskStatus r6 = r2.value(Long.valueOf(CommonExtensionsKt.p(r5))).progress_info(new TaskProgressInfo(0L, 0L)).build();
                Intrinsics.checkNotNullExpressionValue(r6, "Builder()\n              …                 .build()");
                r0[0] = r6;
                TaskStatus.Builder r7 = new TaskStatus.Builder().type(Integer.valueOf(TaskType.TASK_LIVE_TIME.getValue()));
                if (r12 == null) goto L9;
                Integer r8 = r12.video_show_time;
            L10:
                TaskStatus r9 = r7.value(Long.valueOf(CommonExtensionsKt.o(r8))).progress_info(new TaskProgressInfo(0L, 0L)).build();
                Intrinsics.checkNotNullExpressionValue(r9, "Builder()\n              …                 .build()");
                r0[1] = r9;
                TaskStatus.Builder r10 = new TaskStatus.Builder().type(Integer.valueOf(TaskType.TASK_FANS.getValue()));
                if (r12 == null) goto L13;
                r4 = r12.video_fan_count;
            L13:
                TaskStatus r13 = r10.value(Long.valueOf(CommonExtensionsKt.o(r4))).progress_info(new TaskProgressInfo(0L, 0L)).build();
                Intrinsics.checkNotNullExpressionValue(r13, "Builder()\n              …                 .build()");
                r0[2] = r13;
                r1.invoke(kotlin.collections.r.p(r0), kotlin.collections.j0.h(), null, null, "", 0L);
                return;
            L9:
                r8 = null;
                goto L10
            L5:
                r5 = null;
                goto L6
            }

            @Override // androidx.lifecycle.u
            public /* bridge */ /* synthetic */ void onChanged(GetEndPageRes r1) {
                a(r1);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(LiveDataViewModel r1, kotlin.jvm.functions.q<? super List<TaskStatus>, ? super Map<Integer, TaskConfig>, ? super NobleConfInfo, ? super NobleTaskData, ? super String, ? super Long, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable GetShowAnchorCurrentLiveCharmRes r6) {
            this.a.Ze().o(this);
            this.a.af().j(this.a.mo770getLifeCycleOwner(), new C1276a(this.a, this.b, r6));
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(GetShowAnchorCurrentLiveCharmRes r1) {
            a(r1);
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.proto.callback.k<GetTaskInfoRes> {
        final /* synthetic */ u g;
        final /* synthetic */ LiveDataViewModel h;
        final /* synthetic */ kotlin.jvm.functions.q<List<TaskStatus>, Map<Integer, TaskConfig>, NobleConfInfo, NobleTaskData, String, Long, Unit> i;

        @SourceDebugExtension
        public static final class a implements androidx.lifecycle.u<Map<Integer, ? extends TaskConfig>> {
            final /* synthetic */ kotlin.jvm.functions.q<List<TaskStatus>, Map<Integer, TaskConfig>, NobleConfInfo, NobleTaskData, String, Long, Unit> a;
            final /* synthetic */ GetTaskInfoRes b;
            final /* synthetic */ u c;
            final /* synthetic */ LiveDataViewModel d;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.component.channellist.ui.u$b$a$a, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class RunnableC1277a implements Runnable {
                final /* synthetic */ a a;

                public RunnableC1277a(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    StarModel.a.c().o(this.a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(kotlin.jvm.functions.q<? super List<TaskStatus>, ? super Map<Integer, TaskConfig>, ? super NobleConfInfo, ? super NobleTaskData, ? super String, ? super Long, Unit> r1, GetTaskInfoRes r2, u r3, LiveDataViewModel r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            public void a(@Nullable Map<Integer, TaskConfig> r9) {
                com.yy.base.taskexecutor.u.X(new RunnableC1277a(this), 0);
                if (r9 != null) goto L5;
            L8:
                boolean r0 = true;
            L9:
                if (r0 == true) goto L14;
                kotlin.jvm.functions.q<List<TaskStatus>, Map<Integer, TaskConfig>, NobleConfInfo, NobleTaskData, String, Long, Unit> r1 = this.a;
                List<TaskStatus> r2 = this.b.infos;
                Intrinsics.checkNotNullExpressionValue(r2, "res.infos");
                if (r9 != null) goto L13;
                r9 = kotlin.collections.j0.h();
            L13:
                Map<Integer, TaskConfig> r3 = r9;
                GetTaskInfoRes r10 = this.b;
                NobleConfInfo r4 = r10.noble_conf;
                NobleTaskData r5 = r10.noble_data;
                String r6 = r10.zone;
                Intrinsics.checkNotNullExpressionValue(r6, "res.zone");
                Long r7 = this.b.live_begin_ts;
                Intrinsics.checkNotNullExpressionValue(r7, "res.live_begin_ts");
                r1.invoke(r2, r3, r4, r5, r6, r7);
                return;
            L14:
                u.a(this.c, this.d, this.a);
                return;
            L5:
                if (r9.isEmpty() == true) goto L8;
                r0 = false;
                goto L9
            }

            @Override // androidx.lifecycle.u
            public /* bridge */ /* synthetic */ void onChanged(Map<Integer, ? extends TaskConfig> r1) {
                a(r1);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(u r1, LiveDataViewModel r2, kotlin.jvm.functions.q<? super List<TaskStatus>, ? super Map<Integer, TaskConfig>, ? super NobleConfInfo, ? super NobleTaskData, ? super String, ? super Long, Unit> r3, String r4) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            super(r4);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetTaskInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            u.a(this.g, this.h, this.i);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetTaskInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetTaskInfoRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            super.w(r10, r11, r13);
            List<TaskStatus> r14 = r10.infos;
            if (r14 == null) goto L9;
            ArrayList r0 = new ArrayList(kotlin.collections.r.w(r14, 10));
            Iterator<T> r15 = r14.iterator();
        L6:
            if (r15.hasNext() == false) goto L8;
            TaskStatus r1 = (TaskStatus) r15.next();
            r0.add("\ntype " + r1.type + ": value " + r1.value + ", progress value " + r1.progress_info.value + ", progress max " + r1.progress_info.max_value + ", guide_info.cond_value " + r1.guide_info.cond_value + ",guide_info.add_starry " + r1.guide_info.add_starry + " \n");
            goto L6
        L8:
            String r16 = kotlin.collections.r.r0(r0, "", null, null, 0, null, null, 62, null);
        L10:
            com.yy.base.logger.m.l("LiveDataLayoutV2", "GetTaskInfoReq " + r16, new Object[0]);
            if (q(r11) == false) goto L13;
            StarModel.a.c().k(new a(this.i, r10, this.g, this.h));
            return;
        L13:
            u.a(this.g, this.h, this.i);
            return;
        L9:
            r16 = null;
            goto L10
        }
    }

    public u() {
    }

    public static final /* synthetic */ void a(u r0, LiveDataViewModel r1, kotlin.jvm.functions.q r2) {
        r0.b(r1, r2);
    }

    private final void b(LiveDataViewModel r4, kotlin.jvm.functions.q<? super List<TaskStatus>, ? super Map<Integer, TaskConfig>, ? super NobleConfInfo, ? super NobleTaskData, ? super String, ? super Long, Unit> r5) {
        com.yy.base.logger.m.d("LiveDataLayoutV2", "fallback 星光任务接口，使用旧接口数据", new Object[0]);
        r4.Ze().j(r4.mo770getLifeCycleOwner(), new a(r4, r5));
    }

    public void c(@NotNull String r5, @NotNull LiveDataViewModel r6, @NotNull kotlin.jvm.functions.q<? super List<TaskStatus>, ? super Map<Integer, TaskConfig>, ? super NobleConfInfo, ? super NobleTaskData, ? super String, ? super Long, Unit> r7) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "liveVM");
        Intrinsics.checkNotNullParameter(r7, "next");
        com.yy.hiyo.proto.r.o().I(r5, new GetTaskInfoReq.Builder().build(), new b(this, r6, r7, "LiveDataLayoutV2.GetTaskInfoReq"));
    }
}
