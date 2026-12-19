package ikxd.gameresult;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PKWinStreakContext extends AndroidMessage<PKWinStreakContext, Builder> {
    public static final ProtoAdapter<PKWinStreakContext> ADAPTER = null;
    public static final Parcelable.Creator<PKWinStreakContext> CREATOR = null;
    public static final String DEFAULT_WIN_STREAK_CONTEXT = "";
    public static final Long DEFAULT_WIN_STREAK_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String win_streak_context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long win_streak_count;

    public static final class Builder extends Message.Builder<PKWinStreakContext, Builder> {
        public String win_streak_context;
        public long win_streak_count;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PKWinStreakContext build() {
            return new PKWinStreakContext(Long.valueOf(this.win_streak_count), this.win_streak_context, super.buildUnknownFields());
        }

        public Builder win_streak_context(String r1) {
            this.win_streak_context = r1;
            return this;
        }

        public Builder win_streak_count(Long r3) {
            this.win_streak_count = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PKWinStreakContext> r0 = ProtoAdapter.newMessageAdapter(PKWinStreakContext.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WIN_STREAK_COUNT = 0L;
    }

    public PKWinStreakContext(Long r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PKWinStreakContext(Long r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.win_streak_count = r2;
        this.win_streak_context = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PKWinStreakContext) == true) goto L8;
        return false;
    L8:
        PKWinStreakContext r6 = (PKWinStreakContext) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.win_streak_count, r6.win_streak_count) == false) goto L15;
        if (Internal.equals(this.win_streak_context, r6.win_streak_context) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.win_streak_count;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.win_streak_context;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.win_streak_count = this.win_streak_count.longValue();
        r0.win_streak_context = this.win_streak_context;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
