package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetUserResultCoinInfoReq extends AndroidMessage<GetUserResultCoinInfoReq, Builder> {
    public static final ProtoAdapter<GetUserResultCoinInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserResultCoinInfoReq> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Boolean DEFAULT_IS_QUIT = null;
    public static final String DEFAULT_ROOMID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_quit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String roomid;

    public static final class Builder extends Message.Builder<GetUserResultCoinInfoReq, Builder> {
        public BaseReq base;
        public String game_id;
        public boolean is_quit;
        public String roomid;

        public Builder() {
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserResultCoinInfoReq build() {
            return new GetUserResultCoinInfoReq(this.base, this.roomid, Boolean.valueOf(this.is_quit), this.game_id, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder is_quit(Boolean r1) {
            this.is_quit = r1.booleanValue();
            return this;
        }

        public Builder roomid(String r1) {
            this.roomid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserResultCoinInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetUserResultCoinInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_QUIT = Boolean.FALSE;
    }

    public GetUserResultCoinInfoReq(BaseReq r7, String r8, Boolean r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetUserResultCoinInfoReq(BaseReq r2, String r3, Boolean r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.base = r2;
        this.roomid = r3;
        this.is_quit = r4;
        this.game_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserResultCoinInfoReq) == true) goto L8;
        return false;
    L8:
        GetUserResultCoinInfoReq r6 = (GetUserResultCoinInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L19;
        if (Internal.equals(this.roomid, r6.roomid) == false) goto L19;
        if (Internal.equals(this.is_quit, r6.is_quit) == false) goto L19;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.roomid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_quit;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.game_id;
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
        r0.base = this.base;
        r0.roomid = this.roomid;
        r0.is_quit = this.is_quit.booleanValue();
        r0.game_id = this.game_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
