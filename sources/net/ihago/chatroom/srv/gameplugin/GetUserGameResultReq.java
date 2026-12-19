package net.ihago.chatroom.srv.gameplugin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserGameResultReq extends AndroidMessage<GetUserGameResultReq, Builder> {
    public static final ProtoAdapter<GetUserGameResultReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserGameResultReq> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Boolean DEFAULT_GET_HOME_RANK_INFO = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean get_home_rank_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> home_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetUserGameResultReq, Builder> {
        public String game_id;
        public boolean get_home_rank_info;
        public List<String> home_id;
        public long uid;

        public Builder() {
            this.home_id = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserGameResultReq build() {
            return new GetUserGameResultReq(Long.valueOf(this.uid), this.game_id, Boolean.valueOf(this.get_home_rank_info), this.home_id, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder get_home_rank_info(Boolean r1) {
            this.get_home_rank_info = r1.booleanValue();
            return this;
        }

        public Builder home_id(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.home_id = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserGameResultReq> r0 = ProtoAdapter.newMessageAdapter(GetUserGameResultReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_GET_HOME_RANK_INFO = Boolean.FALSE;
    }

    public GetUserGameResultReq(Long r7, String r8, Boolean r9, List<String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetUserGameResultReq(Long r2, String r3, Boolean r4, List<String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.game_id = r3;
        this.get_home_rank_info = r4;
        this.home_id = Internal.immutableCopyOf("home_id", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserGameResultReq) == true) goto L8;
        return false;
    L8:
        GetUserGameResultReq r6 = (GetUserGameResultReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L19;
        if (Internal.equals(this.get_home_rank_info, r6.get_home_rank_info) == false) goto L19;
        if (this.home_id.equals(r6.home_id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.game_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.get_home_rank_info;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.home_id.hashCode();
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
        r0.uid = this.uid.longValue();
        r0.game_id = this.game_id;
        r0.get_home_rank_info = this.get_home_rank_info.booleanValue();
        r0.home_id = Internal.copyOf(this.home_id);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
