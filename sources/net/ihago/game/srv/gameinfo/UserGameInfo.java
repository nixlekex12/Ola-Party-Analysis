package net.ihago.game.srv.gameinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserGameInfo extends AndroidMessage<UserGameInfo, Builder> {
    public static final ProtoAdapter<UserGameInfo> ADAPTER = null;
    public static final Parcelable.Creator<UserGameInfo> CREATOR = null;
    public static final Long DEFAULT_ASSIST_WIN_COUNT = null;
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_PLAYE_COUNT = null;
    public static final Long DEFAULT_WIN_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long assist_win_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long playe_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long win_count;

    public static final class Builder extends Message.Builder<UserGameInfo, Builder> {
        public long assist_win_count;
        public String gid;
        public long playe_count;
        public long win_count;

        public Builder() {
        }

        public Builder assist_win_count(Long r3) {
            this.assist_win_count = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserGameInfo build() {
            return new UserGameInfo(this.gid, Long.valueOf(this.win_count), Long.valueOf(this.playe_count), Long.valueOf(this.assist_win_count), super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder playe_count(Long r3) {
            this.playe_count = r3.longValue();
            return this;
        }

        public Builder win_count(Long r3) {
            this.win_count = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserGameInfo> r0 = ProtoAdapter.newMessageAdapter(UserGameInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WIN_COUNT = 0L;
        DEFAULT_PLAYE_COUNT = 0L;
        DEFAULT_ASSIST_WIN_COUNT = 0L;
    }

    public UserGameInfo(String r7, Long r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public UserGameInfo(String r2, Long r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.gid = r2;
        this.win_count = r3;
        this.playe_count = r4;
        this.assist_win_count = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserGameInfo) == true) goto L8;
        return false;
    L8:
        UserGameInfo r6 = (UserGameInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L19;
        if (Internal.equals(this.win_count, r6.win_count) == false) goto L19;
        if (Internal.equals(this.playe_count, r6.playe_count) == false) goto L19;
        if (Internal.equals(this.assist_win_count, r6.assist_win_count) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.win_count;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.playe_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.assist_win_count;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.gid = this.gid;
        r0.win_count = this.win_count.longValue();
        r0.playe_count = this.playe_count.longValue();
        r0.assist_win_count = this.assist_win_count.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
