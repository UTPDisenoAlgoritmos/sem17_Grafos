import pe.utp.*; import java.nio.file.*; import java.util.*;
public class Smoke {
 static void check(boolean b) { if(!b) throw new AssertionError(); }
 static void reject(Runnable r) { try { r.run(); throw new AssertionError(); } catch(IllegalStateException expected) {} }
 public static void main(String[] a) throws Exception {
  var g=Grafo.leerCsv(Path.of("datos/enlaces.csv"),List.of("A","B","C","D","E","F"));
  for(var v:g.vertices()) { var p=Prim.resolver(g,v);check(p.costoTotal()==13&&p.elegidas().size()==5); }
  check(Kruskal.resolver(g).costoTotal()==13);
  var changed=new ArrayList<Arista>();for(var e:g.aristas())changed.add(e.origen().equals("B")&&e.destino().equals("D")?new Arista("B","D",9):e);
  var h=new Grafo(g.vertices(),changed);check(Prim.resolver(h,"F").costoTotal()==15&&Kruskal.resolver(h).costoTotal()==15);
  var d=new Grafo(g.vertices(),g.aristas().stream().filter(e->!e.origen().equals("F")&&!e.destino().equals("F")).toList());reject(()->Prim.resolver(d,"A"));reject(()->Kruskal.resolver(d));
  var s=new Grafo(List.of("A"),List.of());check(Prim.resolver(s,"A").costoTotal()==0&&Kruskal.resolver(s).costoTotal()==0);
  var t=new Grafo(List.of("A","B","C"),List.of(new Arista("A","B",1),new Arista("A","C",1),new Arista("B","C",1)));check(Prim.resolver(t,"C").costoTotal()==2&&Kruskal.resolver(t).costoTotal()==2);
  System.out.println("OK: seis orígenes, Kruskal, variante, desconexión, vértice único y empate.");
 }
}
