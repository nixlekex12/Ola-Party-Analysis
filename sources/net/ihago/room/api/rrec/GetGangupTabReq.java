package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGangupTabReq extends AndroidMessage<GetGangupTabReq, Builder> {
    public static final ProtoAdapter<GetGangupTabReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGangupTabReq> CREATOR = null;
    public static final String DEFAULT_SEX = "";
    public static final Long DEFAULT_TAB_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> convene_filters;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> gids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long tab_id;

    public static final class Builder extends Message.Builder<GetGangupTabReq, Builder> {
        public Map<String, String> convene_filters;
        public List<String> gids;
        public String sex;
        public long tab_id;

        public Builder() {
            this.gids = Internal.newMutableList();
            this.convene_filters = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGangupTabReq build() {
            return new GetGangupTabReq(this.gids, this.sex, this.convene_filters, Long.valueOf(this.tab_id), super.buildUnknownFields());
        }

        public Builder convene_filters(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.convene_filters = r1;
            return this;
        }

        public Builder gids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gids = r1;
            return this;
        }

        public Builder sex(String r1) {
            this.sex = r1;
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGangupTabReq> r0 = ProtoAdapter.newMessageAdapter(GetGangupTabReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_ID = 0L;
    }

    public GetGangupTabReq(List<String> r7, String r8, Map<String, String> r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetGangupTabReq(List<String> r2, String r3, Map<String, String> r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.gids = Internal.immutableCopyOf("gids", r2);
        this.sex = r3;
        this.convene_filters = Internal.immutableCopyOf("convene_filters", r4);
        this.tab_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGangupTabReq) == true) goto L8;
        return false;
    L8:
        GetGangupTabReq r6 = (GetGangupTabReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.gids.equals(r6.gids) == false) goto L19;
        if (Internal.equals(this.sex, r6.sex) == false) goto L19;
        if (this.convene_filters.equals(r6.convene_filters) == false) goto L19;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.gids.hashCode()) * 37;
        String r2 = this.sex;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.convene_filters.hashCode()) * 37;
        Long r6 = this.tab_id;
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
        r0.gids = Internal.copyOf(this.gids);
        r0.sex = this.sex;
        r0.convene_filters = Internal.copyOf(this.convene_filters);
        r0.tab_id = this.tab_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
