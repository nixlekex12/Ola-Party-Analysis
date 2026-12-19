package ikxd.gameresult;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PKWinStreakPush extends AndroidMessage<PKWinStreakPush, Builder> {
    public static final ProtoAdapter<PKWinStreakPush> ADAPTER = null;
    public static final Parcelable.Creator<PKWinStreakPush> CREATOR = null;
    public static final String DEFAULT_ROOMID = "";
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_WIN_STREAK_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String roomId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    @WireField(adapter = "ikxd.gameresult.PKWinStreakContext#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<PKWinStreakContext> win_streak_context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long win_streak_count;

    @WireField(adapter = "ikxd.gameresult.PKWinStreakGameInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<PKWinStreakGameInfo> win_streak_game_infos;

    public static final class Builder extends Message.Builder<PKWinStreakPush, Builder> {
        public String roomId;
        public long uid;
        public List<PKWinStreakContext> win_streak_context;
        public long win_streak_count;
        public List<PKWinStreakGameInfo> win_streak_game_infos;

        public Builder() {
            this.win_streak_game_infos = Internal.newMutableList();
            this.win_streak_context = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PKWinStreakPush build() {
            return new PKWinStreakPush(this.roomId, Long.valueOf(this.uid), Long.valueOf(this.win_streak_count), this.win_streak_game_infos, this.win_streak_context, super.buildUnknownFields());
        }

        public Builder roomId(String r1) {
            this.roomId = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder win_streak_context(List<PKWinStreakContext> r1) {
            Internal.checkElementsNotNull(r1);
            this.win_streak_context = r1;
            return this;
        }

        public Builder win_streak_count(Long r3) {
            this.win_streak_count = r3.longValue();
            return this;
        }

        public Builder win_streak_game_infos(List<PKWinStreakGameInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.win_streak_game_infos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PKWinStreakPush> r0 = ProtoAdapter.newMessageAdapter(PKWinStreakPush.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_WIN_STREAK_COUNT = 0L;
    }

    public PKWinStreakPush(String r8, Long r9, Long r10, List<PKWinStreakGameInfo> r11, List<PKWinStreakContext> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public PKWinStreakPush(String r2, Long r3, Long r4, List<PKWinStreakGameInfo> r5, List<PKWinStreakContext> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.roomId = r2;
        this.uid = r3;
        this.win_streak_count = r4;
        this.win_streak_game_infos = Internal.immutableCopyOf("win_streak_game_infos", r5);
        this.win_streak_context = Internal.immutableCopyOf("win_streak_context", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PKWinStreakPush) == true) goto L8;
        return false;
    L8:
        PKWinStreakPush r6 = (PKWinStreakPush) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.roomId, r6.roomId) == false) goto L21;
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.win_streak_count, r6.win_streak_count) == false) goto L21;
        if (this.win_streak_game_infos.equals(r6.win_streak_game_infos) == false) goto L21;
        if (this.win_streak_context.equals(r6.win_streak_context) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.roomId;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.win_streak_count;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((((r8 + r3) * 37) + this.win_streak_game_infos.hashCode()) * 37) + this.win_streak_context.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.roomId = this.roomId;
        r0.uid = this.uid.longValue();
        r0.win_streak_count = this.win_streak_count.longValue();
        r0.win_streak_game_infos = Internal.copyOf(this.win_streak_game_infos);
        r0.win_streak_context = Internal.copyOf(this.win_streak_context);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
