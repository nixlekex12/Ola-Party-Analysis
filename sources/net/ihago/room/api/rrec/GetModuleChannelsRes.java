package net.ihago.room.api.rrec;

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
public final class GetModuleChannelsRes extends AndroidMessage<GetModuleChannelsRes, Builder> {
    public static final ProtoAdapter<GetModuleChannelsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetModuleChannelsRes> CREATOR = null;
    public static final Boolean DEFAULT_HAS_MORE = null;
    public static final Long DEFAULT_OFFSET = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<RoomTabItem> channels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long offset;

    @WireField(adapter = "net.ihago.room.api.rrec.PartyMaster#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<PartyMaster> party_masters;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 10)
    public final List<String> room_countries;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String token;

    public static final class Builder extends Message.Builder<GetModuleChannelsRes, Builder> {
        public List<RoomTabItem> channels;
        public boolean has_more;
        public long offset;
        public List<PartyMaster> party_masters;
        public Result result;
        public List<String> room_countries;
        public String token;

        public Builder() {
            this.channels = Internal.newMutableList();
            this.party_masters = Internal.newMutableList();
            this.room_countries = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetModuleChannelsRes build() {
            return new GetModuleChannelsRes(this.result, this.channels, Long.valueOf(this.offset), this.party_masters, Boolean.valueOf(this.has_more), this.token, this.room_countries, super.buildUnknownFields());
        }

        public Builder channels(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.channels = r1;
            return this;
        }

        public Builder has_more(Boolean r1) {
            this.has_more = r1.booleanValue();
            return this;
        }

        public Builder offset(Long r3) {
            this.offset = r3.longValue();
            return this;
        }

        public Builder party_masters(List<PartyMaster> r1) {
            Internal.checkElementsNotNull(r1);
            this.party_masters = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder room_countries(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.room_countries = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetModuleChannelsRes> r0 = ProtoAdapter.newMessageAdapter(GetModuleChannelsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OFFSET = 0L;
        DEFAULT_HAS_MORE = Boolean.FALSE;
    }

    public GetModuleChannelsRes(Result r10, List<RoomTabItem> r11, Long r12, List<PartyMaster> r13, Boolean r14, String r15, List<String> r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetModuleChannelsRes(Result r2, List<RoomTabItem> r3, Long r4, List<PartyMaster> r5, Boolean r6, String r7, List<String> r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.channels = Internal.immutableCopyOf("channels", r3);
        this.offset = r4;
        this.party_masters = Internal.immutableCopyOf("party_masters", r5);
        this.has_more = r6;
        this.token = r7;
        this.room_countries = Internal.immutableCopyOf("room_countries", r8);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetModuleChannelsRes) == true) goto L8;
        return false;
    L8:
        GetModuleChannelsRes r6 = (GetModuleChannelsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (this.channels.equals(r6.channels) == false) goto L25;
        if (Internal.equals(this.offset, r6.offset) == false) goto L25;
        if (this.party_masters.equals(r6.party_masters) == false) goto L25;
        if (Internal.equals(this.has_more, r6.has_more) == false) goto L25;
        if (Internal.equals(this.token, r6.token) == false) goto L25;
        if (this.room_countries.equals(r6.room_countries) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.channels.hashCode()) * 37;
        Long r6 = this.offset;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.party_masters.hashCode()) * 37;
        Boolean r9 = this.has_more;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.token;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.room_countries.hashCode();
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
        r0.result = this.result;
        r0.channels = Internal.copyOf(this.channels);
        r0.offset = this.offset.longValue();
        r0.party_masters = Internal.copyOf(this.party_masters);
        r0.has_more = this.has_more.booleanValue();
        r0.token = this.token;
        r0.room_countries = Internal.copyOf(this.room_countries);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
