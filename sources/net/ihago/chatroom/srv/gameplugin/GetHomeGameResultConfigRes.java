package net.ihago.chatroom.srv.gameplugin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetHomeGameResultConfigRes extends AndroidMessage<GetHomeGameResultConfigRes, Builder> {
    public static final ProtoAdapter<GetHomeGameResultConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetHomeGameResultConfigRes> CREATOR = null;
    public static final String DEFAULT_RANK_PAGE_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> game_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String rank_page_url;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetHomeGameResultConfigRes, Builder> {
        public List<String> game_ids;
        public String rank_page_url;
        public Result result;

        public Builder() {
            this.game_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHomeGameResultConfigRes build() {
            return new GetHomeGameResultConfigRes(this.result, this.rank_page_url, this.game_ids, super.buildUnknownFields());
        }

        public Builder game_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_ids = r1;
            return this;
        }

        public Builder rank_page_url(String r1) {
            this.rank_page_url = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetHomeGameResultConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetHomeGameResultConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetHomeGameResultConfigRes(Result r2, String r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetHomeGameResultConfigRes(Result r2, String r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.rank_page_url = r3;
        this.game_ids = Internal.immutableCopyOf("game_ids", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHomeGameResultConfigRes) == true) goto L8;
        return false;
    L8:
        GetHomeGameResultConfigRes r6 = (GetHomeGameResultConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.rank_page_url, r6.rank_page_url) == false) goto L17;
        if (this.game_ids.equals(r6.game_ids) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.rank_page_url;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.game_ids.hashCode();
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
        r0.result = this.result;
        r0.rank_page_url = this.rank_page_url;
        r0.game_ids = Internal.copyOf(this.game_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
