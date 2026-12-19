package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AIVerifierCallBackNewReq extends AndroidMessage<AIVerifierCallBackNewReq, Builder> {
    public static final ProtoAdapter<AIVerifierCallBackNewReq> ADAPTER = null;
    public static final Parcelable.Creator<AIVerifierCallBackNewReq> CREATOR = null;
    public static final String DEFAULT_SERVERID = "";
    public static final String DEFAULT_TASKID = "";
    public static final String DEFAULT_TRACEID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.AIVerifierCallBackNewReq$AIResult#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<AIResult> resultlist;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String serverid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String taskid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String traceid;

    public static final class AIResult extends AndroidMessage<AIResult, Builder> {
        public static final ProtoAdapter<AIResult> ADAPTER = null;
        public static final Parcelable.Creator<AIResult> CREATOR = null;
        public static final Integer DEFAULT_CODE = null;
        public static final String DEFAULT_MSG = "";
        public static final String DEFAULT_URL = "";
        private static final long serialVersionUID = 0;

        @WireField(adapter = "net.ihago.bbs.srv.mgr.AIVerifierCallBackNewReq$AIResult$Results#ADAPTER", tag = 7)
        public final Results Result;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
        public final Integer code;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final Map<String, String> context;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
        public final String msg;

        @WireField(adapter = "net.ihago.bbs.srv.mgr.AIVerifierCallBackNewReq$AIResult$PredictResult#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
        public final List<PredictResult> result_list;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String url;

        public static final class Builder extends Message.Builder<AIResult, Builder> {
            public Results Result;
            public int code;
            public Map<String, String> context;
            public String msg;
            public List<PredictResult> result_list;
            public String url;

            public Builder() {
                this.context = Internal.newMutableMap();
                this.result_list = Internal.newMutableList();
            }

            public Builder Result(Results r1) {
                this.Result = r1;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public AIResult build() {
                return new AIResult(this.url, this.context, Integer.valueOf(this.code), this.msg, this.result_list, this.Result, super.buildUnknownFields());
            }

            public Builder code(Integer r1) {
                this.code = r1.intValue();
                return this;
            }

            public Builder context(Map<String, String> r1) {
                Internal.checkElementsNotNull(r1);
                this.context = r1;
                return this;
            }

            public Builder msg(String r1) {
                this.msg = r1;
                return this;
            }

            public Builder result_list(List<PredictResult> r1) {
                Internal.checkElementsNotNull(r1);
                this.result_list = r1;
                return this;
            }

            public Builder url(String r1) {
                this.url = r1;
                return this;
            }
        }

        public static final class PredictResult extends AndroidMessage<PredictResult, Builder> {
            public static final ProtoAdapter<PredictResult> ADAPTER = null;
            public static final Parcelable.Creator<PredictResult> CREATOR = null;
            public static final String DEFAULT_LABEL = "";
            public static final String DEFAULT_MODEL = "";
            public static final Float DEFAULT_RATIO = null;
            private static final long serialVersionUID = 0;
            private boolean __isDefaultInstance;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
            public final String label;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
            public final String model;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
            public final Float ratio;

            public static final class Builder extends Message.Builder<PredictResult, Builder> {
                public String label;
                public String model;
                public float ratio;

                public Builder() {
                }

                @Override // com.squareup.wire.Message.Builder
                public /* bridge */ /* synthetic */ Message build() {
                    return build();
                }

                @Override // com.squareup.wire.Message.Builder
                public PredictResult build() {
                    return new PredictResult(Float.valueOf(this.ratio), this.model, this.label, super.buildUnknownFields());
                }

                public Builder label(String r1) {
                    this.label = r1;
                    return this;
                }

                public Builder model(String r1) {
                    this.model = r1;
                    return this;
                }

                public Builder ratio(Float r1) {
                    this.ratio = r1.floatValue();
                    return this;
                }
            }

            static {
                ProtoAdapter<PredictResult> r0 = ProtoAdapter.newMessageAdapter(PredictResult.class);
                ADAPTER = r0;
                CREATOR = AndroidMessage.newCreator(r0);
                DEFAULT_RATIO = Float.valueOf(0.0f);
            }

            public PredictResult(Float r2, String r3, String r4) {
                this(r2, r3, r4, ByteString.EMPTY);
            }

            public PredictResult(Float r2, String r3, String r4, ByteString r5) {
                super(ADAPTER, r5);
                this.ratio = r2;
                this.model = r3;
                this.label = r4;
            }

            public final boolean __isDefaultInstance() {
                return this.__isDefaultInstance;
            }

            public boolean equals(Object r5) {
                if (r5 != this) goto L6;
                return true;
            L6:
                if ((r5 instanceof PredictResult) == true) goto L8;
                return false;
            L8:
                PredictResult r6 = (PredictResult) r5;
                if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
            L17:
                return false;
            L11:
                if (Internal.equals(this.ratio, r6.ratio) == false) goto L17;
                if (Internal.equals(this.model, r6.model) == false) goto L17;
                if (Internal.equals(this.label, r6.label) == false) goto L17;
                return true;
            }

            public int hashCode() {
                int r0 = this.hashCode;
                if (r0 != 0) goto L17;
                int r1 = unknownFields().hashCode() * 37;
                Float r2 = this.ratio;
                int r3 = 0;
                if (r2 == null) goto L7;
                int r4 = r2.hashCode();
            L8:
                int r5 = (r1 + r4) * 37;
                String r6 = this.model;
                if (r6 == null) goto L11;
                int r7 = r6.hashCode();
            L12:
                int r8 = (r5 + r7) * 37;
                String r9 = this.label;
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
                r0.ratio = this.ratio.floatValue();
                r0.model = this.model;
                r0.label = this.label;
                r0.addUnknownFields(unknownFields());
                return r0;
            }
        }

        public static final class Results extends AndroidMessage<Results, Builder> {
            public static final ProtoAdapter<Results> ADAPTER = null;
            public static final Parcelable.Creator<Results> CREATOR = null;
            private static final long serialVersionUID = 0;
            private boolean __isDefaultInstance;

            @WireField(adapter = "net.ihago.bbs.srv.mgr.AIVerifierCallBackNewReq$AIResult$PredictResult#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
            public final List<PredictResult> predict_result;

            public static final class Builder extends Message.Builder<Results, Builder> {
                public List<PredictResult> predict_result;

                public Builder() {
                    this.predict_result = Internal.newMutableList();
                }

                @Override // com.squareup.wire.Message.Builder
                public /* bridge */ /* synthetic */ Message build() {
                    return build();
                }

                @Override // com.squareup.wire.Message.Builder
                public Results build() {
                    return new Results(this.predict_result, super.buildUnknownFields());
                }

                public Builder predict_result(List<PredictResult> r1) {
                    Internal.checkElementsNotNull(r1);
                    this.predict_result = r1;
                    return this;
                }
            }

            static {
                ProtoAdapter<Results> r0 = ProtoAdapter.newMessageAdapter(Results.class);
                ADAPTER = r0;
                CREATOR = AndroidMessage.newCreator(r0);
            }

            public Results(List<PredictResult> r2) {
                this(r2, ByteString.EMPTY);
            }

            public Results(List<PredictResult> r2, ByteString r3) {
                super(ADAPTER, r3);
                this.predict_result = Internal.immutableCopyOf("predict_result", r2);
            }

            public final boolean __isDefaultInstance() {
                return this.__isDefaultInstance;
            }

            public boolean equals(Object r5) {
                if (r5 != this) goto L6;
                return true;
            L6:
                if ((r5 instanceof Results) == true) goto L8;
                return false;
            L8:
                Results r6 = (Results) r5;
                if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
            L13:
                return false;
            L11:
                if (this.predict_result.equals(r6.predict_result) == false) goto L13;
                return true;
            }

            public int hashCode() {
                int r0 = this.hashCode;
                if (r0 != 0) goto L6;
                int r1 = (unknownFields().hashCode() * 37) + this.predict_result.hashCode();
                this.hashCode = r1;
                return r1;
            L6:
                return r0;
            }

            @Override // com.squareup.wire.Message
            public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
                return newBuilder();
            }

            @Override // com.squareup.wire.Message
            public Builder newBuilder() {
                Builder r0 = new Builder();
                r0.predict_result = Internal.copyOf(this.predict_result);
                r0.addUnknownFields(unknownFields());
                return r0;
            }
        }

        static {
            ProtoAdapter<AIResult> r0 = ProtoAdapter.newMessageAdapter(AIResult.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_CODE = 0;
        }

        public AIResult(String r9, Map<String, String> r10, Integer r11, String r12, List<PredictResult> r13, Results r14) {
            this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
        }

        public AIResult(String r2, Map<String, String> r3, Integer r4, String r5, List<PredictResult> r6, Results r7, ByteString r8) {
            super(ADAPTER, r8);
            this.url = r2;
            this.context = Internal.immutableCopyOf("context", r3);
            this.code = r4;
            this.msg = r5;
            this.result_list = Internal.immutableCopyOf("result_list", r6);
            this.Result = r7;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof AIResult) == true) goto L8;
            return false;
        L8:
            AIResult r6 = (AIResult) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L23:
            return false;
        L11:
            if (Internal.equals(this.url, r6.url) == false) goto L23;
            if (this.context.equals(r6.context) == false) goto L23;
            if (Internal.equals(this.code, r6.code) == false) goto L23;
            if (Internal.equals(this.msg, r6.msg) == false) goto L23;
            if (this.result_list.equals(r6.result_list) == false) goto L23;
            if (Internal.equals(this.Result, r6.Result) == false) goto L23;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L21;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.url;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (((r1 + r4) * 37) + this.context.hashCode()) * 37;
            Integer r6 = this.code;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            String r9 = this.msg;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (((r8 + r10) * 37) + this.result_list.hashCode()) * 37;
            Results r12 = this.Result;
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
            r0.url = this.url;
            r0.context = Internal.copyOf(this.context);
            r0.code = this.code.intValue();
            r0.msg = this.msg;
            r0.result_list = Internal.copyOf(this.result_list);
            r0.Result = this.Result;
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    public static final class Builder extends Message.Builder<AIVerifierCallBackNewReq, Builder> {
        public List<AIResult> resultlist;
        public String serverid;
        public String taskid;
        public String traceid;

        public Builder() {
            this.resultlist = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AIVerifierCallBackNewReq build() {
            return new AIVerifierCallBackNewReq(this.traceid, this.serverid, this.taskid, this.resultlist, super.buildUnknownFields());
        }

        public Builder resultlist(List<AIResult> r1) {
            Internal.checkElementsNotNull(r1);
            this.resultlist = r1;
            return this;
        }

        public Builder serverid(String r1) {
            this.serverid = r1;
            return this;
        }

        public Builder taskid(String r1) {
            this.taskid = r1;
            return this;
        }

        public Builder traceid(String r1) {
            this.traceid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AIVerifierCallBackNewReq> r0 = ProtoAdapter.newMessageAdapter(AIVerifierCallBackNewReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AIVerifierCallBackNewReq(String r7, String r8, String r9, List<AIResult> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public AIVerifierCallBackNewReq(String r2, String r3, String r4, List<AIResult> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.traceid = r2;
        this.serverid = r3;
        this.taskid = r4;
        this.resultlist = Internal.immutableCopyOf("resultlist", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AIVerifierCallBackNewReq) == true) goto L8;
        return false;
    L8:
        AIVerifierCallBackNewReq r6 = (AIVerifierCallBackNewReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.traceid, r6.traceid) == false) goto L19;
        if (Internal.equals(this.serverid, r6.serverid) == false) goto L19;
        if (Internal.equals(this.taskid, r6.taskid) == false) goto L19;
        if (this.resultlist.equals(r6.resultlist) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.traceid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.serverid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.taskid;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.resultlist.hashCode();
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
        r0.traceid = this.traceid;
        r0.serverid = this.serverid;
        r0.taskid = this.taskid;
        r0.resultlist = Internal.copyOf(this.resultlist);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
