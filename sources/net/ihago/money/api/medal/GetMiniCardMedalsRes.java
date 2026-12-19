package net.ihago.money.api.medal;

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
public final class GetMiniCardMedalsRes extends AndroidMessage<GetMiniCardMedalsRes, Builder> {
    public static final ProtoAdapter<GetMiniCardMedalsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMiniCardMedalsRes> CREATOR = null;
    public static final Integer DEFAULT_LIGHT_UP_AMOUNT = null;
    public static final String DEFAULT_WALL_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> gray_medals;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public final List<Integer> light_medals;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer light_up_amount;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String wall_url;

    public static final class Builder extends Message.Builder<GetMiniCardMedalsRes, Builder> {
        public List<Integer> gray_medals;
        public List<Integer> light_medals;
        public int light_up_amount;
        public Result result;
        public String wall_url;

        public Builder() {
            this.light_medals = Internal.newMutableList();
            this.gray_medals = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMiniCardMedalsRes build() {
            return new GetMiniCardMedalsRes(this.result, this.light_medals, this.gray_medals, Integer.valueOf(this.light_up_amount), this.wall_url, super.buildUnknownFields());
        }

        public Builder gray_medals(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.gray_medals = r1;
            return this;
        }

        public Builder light_medals(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.light_medals = r1;
            return this;
        }

        public Builder light_up_amount(Integer r1) {
            this.light_up_amount = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder wall_url(String r1) {
            this.wall_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMiniCardMedalsRes> r0 = ProtoAdapter.newMessageAdapter(GetMiniCardMedalsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIGHT_UP_AMOUNT = 0;
    }

    public GetMiniCardMedalsRes(Result r8, List<Integer> r9, List<Integer> r10, Integer r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetMiniCardMedalsRes(Result r2, List<Integer> r3, List<Integer> r4, Integer r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.light_medals = Internal.immutableCopyOf("light_medals", r3);
        this.gray_medals = Internal.immutableCopyOf("gray_medals", r4);
        this.light_up_amount = r5;
        this.wall_url = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMiniCardMedalsRes) == true) goto L8;
        return false;
    L8:
        GetMiniCardMedalsRes r6 = (GetMiniCardMedalsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.light_medals.equals(r6.light_medals) == false) goto L21;
        if (this.gray_medals.equals(r6.gray_medals) == false) goto L21;
        if (Internal.equals(this.light_up_amount, r6.light_up_amount) == false) goto L21;
        if (Internal.equals(this.wall_url, r6.wall_url) == false) goto L21;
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
        int r5 = (((((r1 + r4) * 37) + this.light_medals.hashCode()) * 37) + this.gray_medals.hashCode()) * 37;
        Integer r6 = this.light_up_amount;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.wall_url;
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
        r0.light_medals = Internal.copyOf(this.light_medals);
        r0.gray_medals = Internal.copyOf(this.gray_medals);
        r0.light_up_amount = this.light_up_amount.intValue();
        r0.wall_url = this.wall_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
