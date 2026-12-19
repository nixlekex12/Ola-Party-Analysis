package net.ihago.chatroom.srv.gameplugin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetHomeGameResultConfigReq extends AndroidMessage<GetHomeGameResultConfigReq, Builder> {
    public static final ProtoAdapter<GetHomeGameResultConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<GetHomeGameResultConfigReq> CREATOR = null;
    public static final Boolean DEFAULT_GET_CONFIG_GAME_IDS = null;
    public static final Boolean DEFAULT_GET_RANK_PAGE_URL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean get_config_game_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean get_rank_page_url;

    public static final class Builder extends Message.Builder<GetHomeGameResultConfigReq, Builder> {
        public boolean get_config_game_ids;
        public boolean get_rank_page_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHomeGameResultConfigReq build() {
            return new GetHomeGameResultConfigReq(Boolean.valueOf(this.get_rank_page_url), Boolean.valueOf(this.get_config_game_ids), super.buildUnknownFields());
        }

        public Builder get_config_game_ids(Boolean r1) {
            this.get_config_game_ids = r1.booleanValue();
            return this;
        }

        public Builder get_rank_page_url(Boolean r1) {
            this.get_rank_page_url = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetHomeGameResultConfigReq> r0 = ProtoAdapter.newMessageAdapter(GetHomeGameResultConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_GET_RANK_PAGE_URL = r1;
        DEFAULT_GET_CONFIG_GAME_IDS = r1;
    }

    public GetHomeGameResultConfigReq(Boolean r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetHomeGameResultConfigReq(Boolean r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.get_rank_page_url = r2;
        this.get_config_game_ids = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHomeGameResultConfigReq) == true) goto L8;
        return false;
    L8:
        GetHomeGameResultConfigReq r6 = (GetHomeGameResultConfigReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.get_rank_page_url, r6.get_rank_page_url) == false) goto L15;
        if (Internal.equals(this.get_config_game_ids, r6.get_config_game_ids) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.get_rank_page_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.get_config_game_ids;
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
        r0.get_rank_page_url = this.get_rank_page_url.booleanValue();
        r0.get_config_game_ids = this.get_config_game_ids.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
