package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MatchInfo extends AndroidMessage<MatchInfo, Builder> {
    public static final ProtoAdapter<MatchInfo> ADAPTER = null;
    public static final Parcelable.Creator<MatchInfo> CREATOR = null;
    public static final Boolean DEFAULT_BEEN_KTV = null;
    public static final Boolean DEFAULT_IS_CTYPE = null;
    public static final Long DEFAULT_SONG_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean been_ktv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> game_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_ctype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long song_id;

    public static final class Builder extends Message.Builder<MatchInfo, Builder> {
        public boolean been_ktv;
        public List<String> game_ids;
        public boolean is_ctype;
        public long song_id;

        public Builder() {
            this.game_ids = Internal.newMutableList();
        }

        public Builder been_ktv(Boolean r1) {
            this.been_ktv = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchInfo build() {
            return new MatchInfo(Boolean.valueOf(this.been_ktv), Long.valueOf(this.song_id), Boolean.valueOf(this.is_ctype), this.game_ids, super.buildUnknownFields());
        }

        public Builder game_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_ids = r1;
            return this;
        }

        public Builder is_ctype(Boolean r1) {
            this.is_ctype = r1.booleanValue();
            return this;
        }

        public Builder song_id(Long r3) {
            this.song_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MatchInfo> r0 = ProtoAdapter.newMessageAdapter(MatchInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_BEEN_KTV = r1;
        DEFAULT_SONG_ID = 0L;
        DEFAULT_IS_CTYPE = r1;
    }

    public MatchInfo(Boolean r7, Long r8, Boolean r9, List<String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public MatchInfo(Boolean r2, Long r3, Boolean r4, List<String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.been_ktv = r2;
        this.song_id = r3;
        this.is_ctype = r4;
        this.game_ids = Internal.immutableCopyOf("game_ids", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchInfo) == true) goto L8;
        return false;
    L8:
        MatchInfo r6 = (MatchInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.been_ktv, r6.been_ktv) == false) goto L19;
        if (Internal.equals(this.song_id, r6.song_id) == false) goto L19;
        if (Internal.equals(this.is_ctype, r6.is_ctype) == false) goto L19;
        if (this.game_ids.equals(r6.game_ids) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.been_ktv;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.song_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_ctype;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.game_ids.hashCode();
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
        r0.been_ktv = this.been_ktv.booleanValue();
        r0.song_id = this.song_id.longValue();
        r0.is_ctype = this.is_ctype.booleanValue();
        r0.game_ids = Internal.copyOf(this.game_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
