package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetSocialPlayGamesReq extends AndroidMessage<GetSocialPlayGamesReq, Builder> {
    public static final ProtoAdapter<GetSocialPlayGamesReq> ADAPTER = null;
    public static final Parcelable.Creator<GetSocialPlayGamesReq> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Long DEFAULT_UID_A = null;
    public static final Long DEFAULT_UID_B = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid_a;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid_b;

    public static final class Builder extends Message.Builder<GetSocialPlayGamesReq, Builder> {
        public String game_id;
        public long uid_a;
        public long uid_b;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSocialPlayGamesReq build() {
            return new GetSocialPlayGamesReq(Long.valueOf(this.uid_a), Long.valueOf(this.uid_b), this.game_id, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder uid_a(Long r3) {
            this.uid_a = r3.longValue();
            return this;
        }

        public Builder uid_b(Long r3) {
            this.uid_b = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetSocialPlayGamesReq> r0 = ProtoAdapter.newMessageAdapter(GetSocialPlayGamesReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID_A = 0L;
        DEFAULT_UID_B = 0L;
    }

    public GetSocialPlayGamesReq(Long r2, Long r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetSocialPlayGamesReq(Long r2, Long r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid_a = r2;
        this.uid_b = r3;
        this.game_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSocialPlayGamesReq) == true) goto L8;
        return false;
    L8:
        GetSocialPlayGamesReq r6 = (GetSocialPlayGamesReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid_a, r6.uid_a) == false) goto L17;
        if (Internal.equals(this.uid_b, r6.uid_b) == false) goto L17;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid_a;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid_b;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.game_id;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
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
        r0.uid_a = this.uid_a.longValue();
        r0.uid_b = this.uid_b.longValue();
        r0.game_id = this.game_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
