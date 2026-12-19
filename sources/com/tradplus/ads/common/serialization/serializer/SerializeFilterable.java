package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSON;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class SerializeFilterable {
    protected List<AfterFilter> afterFilters;
    protected List<BeforeFilter> beforeFilters;
    protected List<ContextValueFilter> contextValueFilters;
    protected List<LabelFilter> labelFilters;
    protected List<NameFilter> nameFilters;
    protected List<PropertyFilter> propertyFilters;
    protected List<PropertyPreFilter> propertyPreFilters;
    protected List<ValueFilter> valueFilters;
    protected boolean writeDirect;

    public SerializeFilterable() {
        this.beforeFilters = null;
        this.afterFilters = null;
        this.propertyFilters = null;
        this.valueFilters = null;
        this.nameFilters = null;
        this.propertyPreFilters = null;
        this.labelFilters = null;
        this.contextValueFilters = null;
        this.writeDirect = true;
    }

    public void addFilter(SerializeFilter r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if ((r3 instanceof PropertyPreFilter) == false) goto L8;
        getPropertyPreFilters().add((PropertyPreFilter) r3);
    L8:
        if ((r3 instanceof NameFilter) == false) goto L11;
        getNameFilters().add((NameFilter) r3);
    L11:
        if ((r3 instanceof ValueFilter) == false) goto L14;
        getValueFilters().add((ValueFilter) r3);
    L14:
        if ((r3 instanceof ContextValueFilter) == false) goto L17;
        getContextValueFilters().add((ContextValueFilter) r3);
    L17:
        if ((r3 instanceof PropertyFilter) == false) goto L20;
        getPropertyFilters().add((PropertyFilter) r3);
    L20:
        if ((r3 instanceof BeforeFilter) == false) goto L23;
        getBeforeFilters().add((BeforeFilter) r3);
    L23:
        if ((r3 instanceof AfterFilter) == false) goto L26;
        getAfterFilters().add((AfterFilter) r3);
    L26:
        if ((r3 instanceof LabelFilter) == false) goto L29;
        getLabelFilters().add((LabelFilter) r3);
        return;
    }

    public boolean apply(JSONSerializer r3, Object r4, String r5, Object r6) {
        List<PropertyFilter> r7 = r3.propertyFilters;
        if (r7 == null) goto L10;
        Iterator<PropertyFilter> r8 = r7.iterator();
    L6:
        if (r8.hasNext() == false) goto L10;
        if (r8.next().apply(r4, r5, r6) == true) goto L6;
        return false;
    L10:
        List<PropertyFilter> r9 = this.propertyFilters;
        if (r9 == null) goto L18;
        Iterator<PropertyFilter> r10 = r9.iterator();
    L14:
        if (r10.hasNext() == false) goto L26;
        if (r10.next().apply(r4, r5, r6) == true) goto L14;
        return false;
    L26:
        return true;
    L18:
        return true;
    }

    public boolean applyName(JSONSerializer r4, Object r5, String r6) {
        List<PropertyPreFilter> r0 = r4.propertyPreFilters;
        if (r0 == null) goto L10;
        Iterator<PropertyPreFilter> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        if (r1.next().apply(r4, r5, r6) == true) goto L6;
        return false;
    L10:
        List<PropertyPreFilter> r2 = this.propertyPreFilters;
        if (r2 == null) goto L18;
        Iterator<PropertyPreFilter> r3 = r2.iterator();
    L14:
        if (r3.hasNext() == false) goto L26;
        if (r3.next().apply(r4, r5, r6) == true) goto L14;
        return false;
    L26:
        return true;
    L18:
        return true;
    }

    public List<AfterFilter> getAfterFilters() {
        if (this.afterFilters != null) goto L6;
        this.afterFilters = new ArrayList();
        this.writeDirect = false;
    L6:
        return this.afterFilters;
    }

    public List<BeforeFilter> getBeforeFilters() {
        if (this.beforeFilters != null) goto L6;
        this.beforeFilters = new ArrayList();
        this.writeDirect = false;
    L6:
        return this.beforeFilters;
    }

    public List<ContextValueFilter> getContextValueFilters() {
        if (this.contextValueFilters != null) goto L6;
        this.contextValueFilters = new ArrayList();
        this.writeDirect = false;
    L6:
        return this.contextValueFilters;
    }

    public List<LabelFilter> getLabelFilters() {
        if (this.labelFilters != null) goto L6;
        this.labelFilters = new ArrayList();
        this.writeDirect = false;
    L6:
        return this.labelFilters;
    }

    public List<NameFilter> getNameFilters() {
        if (this.nameFilters != null) goto L6;
        this.nameFilters = new ArrayList();
        this.writeDirect = false;
    L6:
        return this.nameFilters;
    }

    public List<PropertyFilter> getPropertyFilters() {
        if (this.propertyFilters != null) goto L6;
        this.propertyFilters = new ArrayList();
        this.writeDirect = false;
    L6:
        return this.propertyFilters;
    }

    public List<PropertyPreFilter> getPropertyPreFilters() {
        if (this.propertyPreFilters != null) goto L6;
        this.propertyPreFilters = new ArrayList();
        this.writeDirect = false;
    L6:
        return this.propertyPreFilters;
    }

    public List<ValueFilter> getValueFilters() {
        if (this.valueFilters != null) goto L6;
        this.valueFilters = new ArrayList();
        this.writeDirect = false;
    L6:
        return this.valueFilters;
    }

    protected String processKey(JSONSerializer r2, Object r3, String r4, Object r5) {
        List<NameFilter> r6 = r2.nameFilters;
        if (r6 == null) goto L8;
        Iterator<NameFilter> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L8;
        r4 = r7.next().process(r3, r4, r5);
    L8:
        List<NameFilter> r8 = this.nameFilters;
        if (r8 == null) goto L14;
        Iterator<NameFilter> r9 = r8.iterator();
    L12:
        if (r9.hasNext() == false) goto L14;
        r4 = r9.next().process(r3, r4, r5);
    L14:
        return r4;
    }

    protected Object processValue(JSONSerializer r8, BeanContext r9, Object r10, String r11, Object r12) {
        return processValue(r8, r9, r10, r11, r12, 0);
    }

    protected Object processValue(JSONSerializer r3, BeanContext r4, Object r5, String r6, Object r7, int r8) {
        if (r7 == null) goto L24;
        int r0 = r3.out.features;
        SerializerFeature r1 = SerializerFeature.WriteNonStringValueAsString;
        if (SerializerFeature.isEnabled(r0, r8, r1) == true) goto L8;
        if (r4 != null) goto L7;
    L13:
        if (r4 == null) goto L24;
        if (r4.isJsonDirect() == false) goto L24;
        r7 = JSON.parse((String) r7);
        goto L24
    L7:
        if ((r4.getFeatures() & r1.mask) == 0) goto L13;
    L8:
        boolean r9 = r7 instanceof Number;
        if (r9 == false) goto L11;
    L17:
        String r2 = null;
        if (r9 == false) goto L21;
        if (r4 == null) goto L21;
        r2 = r4.getFormat();
    L21:
        if (r2 == null) goto L23;
        r7 = new DecimalFormat(r2).format(r7);
        goto L24
    L23:
        r7 = r7.toString();
        goto L24
    L11:
        if ((r7 instanceof Boolean) == false) goto L13;
    L24:
        List<ValueFilter> r10 = r3.valueFilters;
        if (r10 == null) goto L30;
        Iterator<ValueFilter> r11 = r10.iterator();
    L28:
        if (r11.hasNext() == false) goto L30;
        r7 = r11.next().process(r5, r6, r7);
    L30:
        List<ValueFilter> r12 = this.valueFilters;
        if (r12 == null) goto L36;
        Iterator<ValueFilter> r13 = r12.iterator();
    L34:
        if (r13.hasNext() == false) goto L36;
        r7 = r13.next().process(r5, r6, r7);
    L36:
        List<ContextValueFilter> r14 = r3.contextValueFilters;
        if (r14 == null) goto L42;
        Iterator<ContextValueFilter> r15 = r14.iterator();
    L40:
        if (r15.hasNext() == false) goto L42;
        r7 = r15.next().process(r4, r5, r6, r7);
    L42:
        List<ContextValueFilter> r16 = this.contextValueFilters;
        if (r16 == null) goto L48;
        Iterator<ContextValueFilter> r17 = r16.iterator();
    L46:
        if (r17.hasNext() == false) goto L48;
        r7 = r17.next().process(r4, r5, r6, r7);
    L48:
        return r7;
    }

    protected boolean writeDirect(JSONSerializer r2) {
        if (r2.out.writeDirect == true) goto L5;
    L9:
        return false;
    L5:
        if (this.writeDirect == false) goto L9;
        if (r2.writeDirect == false) goto L9;
        return true;
    }
}
