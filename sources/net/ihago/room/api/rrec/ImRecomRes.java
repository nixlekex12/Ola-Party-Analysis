package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ImRecomRes extends AndroidMessage<ImRecomRes, Builder> {
    public static final ProtoAdapter<ImRecomRes> ADAPTER = null;
    public static final Parcelable.Creator<ImRecomRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_GROUP_DISCOVER = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RoomTabItem> channels;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomList#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Map<Integer, RoomList> im_recom_type_chs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_group_discover;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 100)
    public final String token;

    public static final class Builder extends Message.Builder<ImRecomRes, Builder> {
        public List<RoomTabItem> channels;
        public Map<Integer, RoomList> im_recom_type_chs;
        public boolean is_group_discover;
        public Result result;
        public String token;

        public Builder() {
            this.channels = Internal.newMutableList();
            this.im_recom_type_chs = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ImRecomRes build() {
            return new ImRecomRes(this.result, Boolean.valueOf(this.is_group_discover), this.channels, this.im_recom_type_chs, this.token, super.buildUnknownFields());
        }

        public Builder channels(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.channels = r1;
            return this;
        }

        public Builder im_recom_type_chs(Map<Integer, RoomList> r1) {
            Internal.checkElementsNotNull(r1);
            this.im_recom_type_chs = r1;
            return this;
        }

        public Builder is_group_discover(Boolean r1) {
            this.is_group_discover = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ImRecomRes> r0 = ProtoAdapter.newMessageAdapter(ImRecomRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_GROUP_DISCOVER = Boolean.FALSE;
    }

    public ImRecomRes(Result r8, Boolean r9, List<RoomTabItem> r10, Map<Integer, RoomList> r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ImRecomRes(Result r2, Boolean r3, List<RoomTabItem> r4, Map<Integer, RoomList> r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.is_group_discover = r3;
        this.channels = Internal.immutableCopyOf("channels", r4);
        this.im_recom_type_chs = Internal.immutableCopyOf("im_recom_type_chs", r5);
        this.token = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ImRecomRes) == true) goto L8;
        return false;
    L8:
        ImRecomRes r6 = (ImRecomRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.is_group_discover, r6.is_group_discover) == false) goto L21;
        if (this.channels.equals(r6.channels) == false) goto L21;
        if (this.im_recom_type_chs.equals(r6.im_recom_type_chs) == false) goto L21;
        if (Internal.equals(this.token, r6.token) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_group_discover;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this.channels.hashCode()) * 37) + this.im_recom_type_chs.hashCode()) * 37;
        String r9 = this.token;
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
        r0.result = this.result;
        r0.is_group_discover = this.is_group_discover.booleanValue();
        r0.channels = Internal.copyOf(this.channels);
        r0.im_recom_type_chs = Internal.copyOf(this.im_recom_type_chs);
        r0.token = this.token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
