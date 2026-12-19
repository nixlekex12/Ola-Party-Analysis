package net.ihago.money.api.vote;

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
public final class CreateVoteRes extends AndroidMessage<CreateVoteRes, Builder> {
    public static final ProtoAdapter<CreateVoteRes> ADAPTER = null;
    public static final Parcelable.Creator<CreateVoteRes> CREATOR = null;
    public static final String DEFAULT_VOTE_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> text_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String vote_id;

    public static final class Builder extends Message.Builder<CreateVoteRes, Builder> {
        public Result result;
        public List<String> text_list;
        public String vote_id;

        public Builder() {
            this.text_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreateVoteRes build() {
            return new CreateVoteRes(this.result, this.vote_id, this.text_list, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder text_list(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.text_list = r1;
            return this;
        }

        public Builder vote_id(String r1) {
            this.vote_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CreateVoteRes> r0 = ProtoAdapter.newMessageAdapter(CreateVoteRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CreateVoteRes(Result r2, String r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public CreateVoteRes(Result r2, String r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.vote_id = r3;
        this.text_list = Internal.immutableCopyOf("text_list", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateVoteRes) == true) goto L8;
        return false;
    L8:
        CreateVoteRes r6 = (CreateVoteRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.vote_id, r6.vote_id) == false) goto L17;
        if (this.text_list.equals(r6.text_list) == false) goto L17;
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
        String r6 = this.vote_id;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.text_list.hashCode();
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
        r0.vote_id = this.vote_id;
        r0.text_list = Internal.copyOf(this.text_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
