package com.yy.framework.core.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Gravity;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class XQJustifyTextView extends YYTextView {
    private static final String q = null;
    private float a;
    private int b;
    private int c;
    private int d;
    private ArrayList<List<List<String>>> f;
    private int g;
    private ArrayList<List<String>> h;
    private String[] i;
    private List<String> j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;

    static {
        q = XQJustifyTextView.class.getSimpleName();
    }

    public XQJustifyTextView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public XQJustifyTextView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.c = f(getContext(), 15.0f);
        this.d = f(getContext(), 2.0f);
        String[] r6 = {"a", "e", "i", "o", "u"};
        this.i = r6;
        this.j = Arrays.asList(r6);
    }

    private void b(List<List<String>> r2, List<String> r3) {
        if (r2 == null) goto L7;
        if (r3 == null) goto L8;
        r2.add(new ArrayList(r3));
        r3.clear();
        return;
    L8:
        return;
    }

    private synchronized void d(Canvas r9, TextPaint r10) {
        monitor-enter(this);
        int r0 = this.h.size();     // Catch: Throwable -> L17
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L15;
        List<List<String>> r3 = this.f.get(r2);     // Catch: Throwable -> L17
        int r4 = 0;
    L7:
        if (r4 >= r3.size()) goto L13;
        List<String> r5 = r3.get(r4);     // Catch: Throwable -> L17
        if (r4 != (r3.size() - 1)) goto L11;
        g(r9, r5, r10);     // Catch: Throwable -> L17
    L12:
        this.a += getLineHeight() + this.d;     // Catch: Throwable -> L17
        r4 = r4 + 1;     // Catch: Throwable -> L17
        goto L7
    L11:
        h(r9, r5, r10);     // Catch: Throwable -> L17
        goto L12
    L13:
        this.a += this.c;     // Catch: Throwable -> L17
        r2 = r2 + 1;
        goto L4
    L15:
        monitor-exit(this);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public static int f(Context r0, float r1) {
        return (int) ((r1 * r0.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void g(Canvas r4, List<String> r5, TextPaint r6) {
        if (r4 == null) goto L27;
        if (r5 == null) goto L28;
        if (r6 == null) goto L30;
        StringBuilder r0 = new StringBuilder();
        Iterator<String> r7 = r5.iterator();
    L8:
        if (r7.hasNext() == false) goto L13;
        String r1 = r7.next();
        boolean r2 = k(r1);
        r0.append(r1);
        if (r2 == true) goto L8;
        r0.append(" ");
        goto L8
    L13:
        int r3 = this.p;
        if (1001 != r3) goto L17;
        r4.drawText(r0.toString(), this.l, this.a, r6);
        return;
    L17:
        if (1002 != r3) goto L19;
        float r8 = Layout.getDesiredWidth(r0.toString(), getPaint());
        String r9 = r0.toString();
        float r10 = (this.k - r8) - this.l;
    L20:
        r4.drawText(r9, r10, this.a, r6);
        return;
    L19:
        float r11 = Layout.getDesiredWidth(r0.toString(), getPaint());
        r9 = r0.toString();
        r10 = (this.b - r11) / 2.0f;
        goto L20
    L30:
        return;
    L28:
        return;
    }

    private void getParagraphList() {
        CharSequence r0 = getText();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        String r1 = r0.toString().replaceAll("  ", "").replaceAll("   ", "").replaceAll("\\r", "").trim();
        int r2 = 0;
        this.g = 0;
        String[] r3 = r1.split("\\n");
        this.f = new ArrayList();
        this.h = new ArrayList();
        int r4 = r3.length;
    L6:
        if (r2 >= r4) goto L11;
        String r5 = r3[r2];
        if (r5.length() == 0) goto L10;
        this.h.add(j(r5));
    L10:
        r2 = r2 + 1;
        goto L6
    }

    private int getTextGravity() {
        int r0 = getLayoutDirection();
        int r1 = Gravity.getAbsoluteGravity(getGravity(), r0) & 7;
        int r2 = getTextAlignment();
        if (2 != r2) goto L5;
        return 1001;
    L5:
        if (5 != r2) goto L7;
        return 1001;
    L7:
        if (3 == r1) goto L23;
        if (3 != r2) goto L11;
        return 1002;
    L11:
        if (6 == r2) goto L20;
        if (5 == r1) goto L21;
        return 1003;
    L21:
        return 1002;
    L20:
        return 1002;
    L23:
        return 1001;
    }

    private void h(Canvas r6, List<String> r7, TextPaint r8) {
        if (r6 == null) goto L21;
        if (r7 == null) goto L24;
        if (r8 == null) goto L25;
        StringBuilder r0 = new StringBuilder();
        Iterator<String> r1 = r7.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r0.append(r1.next());
        goto L8
    L10:
        float r2 = Layout.getDesiredWidth(r0, getPaint());
        int r3 = this.p;
        if (1001 != r3) goto L15;
    L12:
        int r4 = this.l;
    L13:
        float r5 = r4;
        float r9 = (this.b - r2) / (r7.size() - 1);
        Iterator<String> r10 = r7.iterator();
    L19:
        if (r10.hasNext() == false) goto L26;
        String r11 = r10.next();
        r6.drawText(r11, r5, this.a, getPaint());
        r5 = r5 + (Layout.getDesiredWidth(r11 + "", r8) + r9);
        goto L19
    L26:
        return;
    L15:
        if (1002 != r3) goto L12;
        r4 = this.m;
        goto L13
    L25:
        return;
    L24:
        return;
    }

    private synchronized List<List<String>> i(List<String> r13) {
        monitor-enter(this);
        Log.i(q, "getLineList ");     // Catch: Throwable -> L63
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L63
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L63
        ArrayList r2 = new ArrayList();     // Catch: Throwable -> L63
        String r3 = "";
        int r5 = 0;
    L5:
        if (r5 >= r13.size()) goto L58;
        String r6 = r13.get(r5);     // Catch: Throwable -> L63
        if (TextUtils.isEmpty(r3) == true) goto L13;
        r0.append(r3);     // Catch: Throwable -> L63
        r2.add(r3);     // Catch: Throwable -> L63
        if (k(r3) == true) goto L11;
        r0.append(" ");     // Catch: Throwable -> L63
    L11:
        r3 = "";
    L13:
        if (k(r6) == false) goto L15;
    L14:
        r0.append(r6);     // Catch: Throwable -> L63
    L21:
        r2.add(r6);     // Catch: Throwable -> L63
        if (Layout.getDesiredWidth(r0.toString(), getPaint()) <= this.b) goto L52;
        int r4 = r2.size() - 1;     // Catch: Throwable -> L63
        String r7 = r2.get(r4);     // Catch: Throwable -> L63
        r2.remove(r4);     // Catch: Throwable -> L63
        if (k(r7) == false) goto L26;
    L25:
        b(r1, r2);     // Catch: Throwable -> L63
    L50:
        r0.delete(0, r0.toString().length());     // Catch: Throwable -> L63
        r3 = r7;
        goto L52
    L26:
        String r8 = r0.substring(0, (r0.length() - r7.length()) - 1);     // Catch: Throwable -> L63
        r0.delete(0, r0.toString().length());     // Catch: Throwable -> L63
        r0.append(r8);     // Catch: Throwable -> L63
        r0.append(" ");     // Catch: Throwable -> L63
        int r9 = r7.length();     // Catch: Throwable -> L63
        if (r9 <= 3) goto L25;
        int r10 = 0;
    L30:
        if (r10 >= r9) goto L49;
        String r11 = String.valueOf(r7.charAt(r10));     // Catch: Throwable -> L63
        r0.append(r11);     // Catch: Throwable -> L63
        if (this.j.contains(r11) == false) goto L43;
        int r12 = r10 + 1;     // Catch: Throwable -> L63
        if (r12 >= r9) goto L25;
        r0.append(String.valueOf(r7.charAt(r12)));     // Catch: Throwable -> L63
        if (Layout.getDesiredWidth(r0.toString(), getPaint()) <= this.b) goto L43;
        if (r10 <= 2) goto L25;
        if (r10 > (r9 - 2)) goto L25;
        StringBuilder r14 = new StringBuilder();     // Catch: Throwable -> L63
        r10 = r10 + 2;     // Catch: Throwable -> L63
        r14.append(r7.substring(0, r10));     // Catch: Throwable -> L63
        r14.append("-");     // Catch: Throwable -> L63
        r2.add(r14.toString());     // Catch: Throwable -> L63
        b(r1, r2);     // Catch: Throwable -> L63
    L41:
        r7 = r7.substring(r10, r9);     // Catch: Throwable -> L63
    L43:
        if (Layout.getDesiredWidth(r0.toString(), getPaint()) > this.b) goto L44;
        r10 = r10 + 1;     // Catch: Throwable -> L63
        goto L30
    L44:
        if (r10 <= 2) goto L25;
        if (r10 > (r9 - 2)) goto L25;
        r2.add(r7.substring(0, r10) + "-");     // Catch: Throwable -> L63
        b(r1, r2);     // Catch: Throwable -> L63
        goto L41
    L49:
        r7 = "";
    L52:
        if (r2.size() <= 0) goto L56;
        if (r5 != (r13.size() - 1)) goto L56;
        b(r1, r2);     // Catch: Throwable -> L63
    L56:
        r5 = r5 + 1;     // Catch: Throwable -> L63
        goto L5
    L15:
        int r15 = r5 + 1;     // Catch: Throwable -> L63
        if (r15 >= r13.size()) goto L14;
        if (k(r13.get(r15)) == true) goto L14;
        r0.append(r6);     // Catch: Throwable -> L63
        r0.append(" ");     // Catch: Throwable -> L63
        goto L21
    L58:
        if (TextUtils.isEmpty(r3) == true) goto L60;
        r2.add(r3);     // Catch: Throwable -> L63
        b(r1, r2);     // Catch: Throwable -> L63
    L60:
        this.g += r1.size();     // Catch: Throwable -> L63
        monitor-exit(this);
        return r1;
    L63:
        th = move-exception;
        throw th;
    }

    private synchronized List<String> j(String r8) {
        monitor-enter(this);
    L36:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r8) == false) goto L8;
        ArrayList r9 = new ArrayList();     // Catch: Throwable -> L36
        monitor-exit(this);
        return r9;
    L8:
        Log.i(q, "getWordList ");     // Catch: Throwable -> L36
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L36
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L36
        int r3 = 0;
    L10:
        if (r3 >= r8.length()) goto L32;
        String r4 = String.valueOf(r8.charAt(r3));     // Catch: Throwable -> L36
        if (Objects.equals(r4, " ") == true) goto L28;
        if (e(r4) == false) goto L24;
        if (r1.length() != 0) goto L18;
        boolean r5 = true;
    L19:
        r1.append(r4);     // Catch: Throwable -> L36
        if (r5 == true) goto L30;
        r0.add(r1.toString());     // Catch: Throwable -> L36
        int r6 = r1.length();     // Catch: Throwable -> L36
    L22:
        r1.delete(0, r6);     // Catch: Throwable -> L36
    L30:
        r3 = r3 + 1;     // Catch: Throwable -> L36
        goto L10
    L18:
        r5 = false;
        goto L19
    L24:
        if (k(r1.toString()) == false) goto L26;
        r0.add(r1.toString());     // Catch: Throwable -> L36
        r1.delete(0, r1.length());     // Catch: Throwable -> L36
    L26:
        r1.append(r4);     // Catch: Throwable -> L36
        goto L30
    L28:
        if (TextUtils.isEmpty(r1.toString()) == true) goto L30;
        r0.add(r1.toString().replaceAll(" ", ""));     // Catch: Throwable -> L36
        r6 = r1.length();     // Catch: Throwable -> L36
        goto L22
    L32:
        if (r1.length() == 0) goto L34;
        r0.add(r1.toString());     // Catch: Throwable -> L36
        r1.delete(0, r1.length());     // Catch: Throwable -> L36
    L34:
        monitor-exit(this);
        return r0;
    }

    public boolean e(String r3) {
        String r0 = r3.replaceAll("\\p{P}", "");
        if (r3.length() == r0.length()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public boolean k(String r2) {
        if (r2.getBytes(StandardCharsets.UTF_8).length == r2.length()) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean l() {
        return getText() instanceof Spanned;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.widget.TextView, android.view.View
    protected void onDraw(Canvas r5) {
        if (l() == false) goto L6;
        super.onDraw(r5);
        return;
    L6:
        TextPaint r0 = getPaint();
        r0.setColor(getCurrentTextColor());
        r0.drawableState = getDrawableState();
        this.a = 0.0f;
        this.a += getTextSize() + this.n;
        if (getLayout() != null) goto L9;
        return;
    L9:
        this.p = getTextGravity();
        d(r5, r0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int r4, int r5) {
        super.onMeasure(r4, r5);
        if (l() == false) goto L5;
        return;
    L5:
        this.f = null;
        this.h = null;
        this.a = 0.0f;
        this.k = getMeasuredWidth();
        this.l = getPaddingStart();
        this.m = getPaddingEnd();
        this.n = getPaddingTop();
        this.o = getPaddingBottom();
        this.b = (this.k - this.l) - this.m;
        getParagraphList();
        Iterator<List<String>> r6 = this.h.iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        this.f.add(i(r6.next()));
        goto L7
    L9:
        setMeasuredDimension(this.k, ((((this.f.size() - 1) * this.c) + (this.g * (getLineHeight() + this.d))) + this.n) + this.o);
    }
}
