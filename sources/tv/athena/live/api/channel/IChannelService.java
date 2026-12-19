package tv.athena.live.api.channel;

import com.yy.liveplatform.proto.nano.LpfChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;
import tv.athena.live.api.IDataCallback;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IChannelService {

    @Metadata
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void entranceChannel$default(IChannelService r13, long r14, String r16, long r17, String r19, String r20, String r21, String r22, IDataCallback r23, int r24, Object r25) {
            if (r25 != null) goto L31;
            if ((r24 & 2) == 0) goto L7;
            String r5 = String.valueOf(r14);
        L9:
            if ((r24 & 8) == 0) goto L11;
            String r8 = "";
        L13:
            if ((r24 & 16) == 0) goto L15;
            String r9 = "";
        L17:
            if ((r24 & 32) == 0) goto L19;
            String r10 = "";
        L21:
            if ((r24 & 64) == 0) goto L23;
            String r11 = "";
        L25:
            if ((r24 & TJ.FLAG_FORCESSE3) == 0) goto L27;
            IDataCallback r12 = null;
        L28:
            r13.entranceChannel(r14, r5, r17, r8, r9, r10, r11, r12);
            return;
        L27:
            r12 = r23;
            goto L28
        L23:
            r11 = r22;
            goto L25
        L19:
            r10 = r21;
            goto L21
        L15:
            r9 = r20;
            goto L17
        L11:
            r8 = r19;
            goto L13
        L7:
            r5 = r16;
            goto L9
        L31:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: entranceChannel");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void entranceChannel$default(IChannelService r12, long r13, String r15, String r16, String r17, String r18, String r19, String r20, IDataCallback r21, int r22, Object r23) {
            if (r23 != null) goto L31;
            if ((r22 & 2) == 0) goto L7;
            String r5 = String.valueOf(r13);
        L9:
            if ((r22 & 8) == 0) goto L11;
            String r7 = "";
        L13:
            if ((r22 & 16) == 0) goto L15;
            String r8 = "";
        L17:
            if ((r22 & 32) == 0) goto L19;
            String r9 = "";
        L21:
            if ((r22 & 64) == 0) goto L23;
            String r10 = "";
        L25:
            if ((r22 & TJ.FLAG_FORCESSE3) == 0) goto L27;
            IDataCallback r11 = null;
        L28:
            r12.entranceChannel(r13, r5, r16, r7, r8, r9, r10, r11);
            return;
        L27:
            r11 = r21;
            goto L28
        L23:
            r10 = r20;
            goto L25
        L19:
            r9 = r19;
            goto L21
        L15:
            r8 = r18;
            goto L17
        L11:
            r7 = r17;
            goto L13
        L7:
            r5 = r15;
            goto L9
        L31:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: entranceChannel");
        }
    }

    @Metadata
    public interface EnterChannelListener {
        void onEnterChannel(@NotNull LpfChannel.InviteUserToChannelNotice r1);
    }

    @Metadata
    public static final class EnterChannelResult {
        private final int code;

        @Nullable
        private final LpfChannel.EntranceChannelResp resp;

        public EnterChannelResult(int r1, @Nullable LpfChannel.EntranceChannelResp r2) {
            this.code = r1;
            this.resp = r2;
        }

        public static /* synthetic */ EnterChannelResult copy$default(EnterChannelResult r0, int r1, LpfChannel.EntranceChannelResp r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.code;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.resp;
        L9:
            return r0.copy(r1, r2);
        }

        public final int component1() {
            return this.code;
        }

        @Nullable
        public final LpfChannel.EntranceChannelResp component2() {
            return this.resp;
        }

        @NotNull
        public final EnterChannelResult copy(int r2, @Nullable LpfChannel.EntranceChannelResp r3) {
            return new EnterChannelResult(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L5;
        L15:
            return true;
        L5:
            if ((r5 instanceof EnterChannelResult) == false) goto L14;
            EnterChannelResult r6 = (EnterChannelResult) r5;
            if (this.code != r6.code) goto L9;
            boolean r1 = true;
        L10:
            if (r1 == false) goto L14;
            if (Intrinsics.c(this.resp, r6.resp) == false) goto L14;
        L9:
            r1 = false;
        L14:
            return false;
        }

        public final int getCode() {
            return this.code;
        }

        @Nullable
        public final LpfChannel.EntranceChannelResp getResp() {
            return this.resp;
        }

        public int hashCode() {
            int r0 = this.code * 31;
            LpfChannel.EntranceChannelResp r1 = this.resp;
            if (r1 == null) goto L5;
            int r2 = r1.hashCode();
        L7:
            return r0 + r2;
        L5:
            r2 = 0;
            goto L7
        }

        @NotNull
        public String toString() {
            return "EnterChannelResult(code=" + this.code + ", resp=" + this.resp + ")";
        }
    }

    void addEnterChannelListener(@NotNull EnterChannelListener r1);

    void entranceChannel(long r1, @Nullable String r3, long r4, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable IDataCallback<EnterChannelResult> r10);

    void entranceChannel(long r1, @Nullable String r3, @NotNull String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable IDataCallback<EnterChannelResult> r9);

    void inviteUserToChannelReq(long r1, long r3, @NotNull long[] r5, @NotNull String r6, @Nullable IDataCallback<Integer> r7);

    void leaveChannel(long r1, long r3);

    void leaveChannel(long r1, @NotNull String r3);

    void onLeave();

    void removeEnterChannelListener(@NotNull EnterChannelListener r1);
}
