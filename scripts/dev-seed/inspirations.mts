// Inspirations de démonstration (ADR 0021), reprises des fronts simulés ; visuels dans ./inspirations/<id>.svg.
export interface InspirationSeed {
  id: string;
  title: string;
  excerpt: string;
  body: string;
  productIds: string[];
  status: 'PUBLISHED' | 'DRAFT';
  /** Publication il y a n jours (null pour un brouillon). */
  publishedDaysAgo: number | null;
}

export const INSPIRATIONS: InspirationSeed[] = [
  {
    id: 'i01',
    title: "Le vestiaire capsule de l'hiver",
    excerpt: 'Dix pièces, trente tenues : la méthode pour traverser la saison sans acheter plus.',
    body: "Un vestiaire capsule repose sur une palette courte et des matières qui se répondent. Commencez par un manteau neutre, deux mailles, un pantalon droit et une paire de bottines. Ajoutez ensuite une seule pièce de couleur : elle suffit à renouveler l'ensemble.",
    productIds: ['z04', 'z05', 'u05', 'z16', 'u08', 'a17'],
    status: 'PUBLISHED',
    publishedDaysAgo: 7,
  },
  {
    id: 'i02',
    title: 'Le lin, toute l\'année',
    excerpt: "On le range en septembre, à tort : porté en superposition, il passe l'hiver.",
    body: "Le lin régule la chaleur et se froisse joliment. En hiver, portez la chemise ouverte sur un col roulé fin, ou sous une maille épaisse. La règle : une seule pièce en lin par tenue, et des tons sourds.",
    productIds: ['a03', 'z14', 'z05', 'a09'],
    status: 'PUBLISHED',
    publishedDaysAgo: 14,
  },
  {
    id: 'i03',
    title: 'Trois façons de porter le blazer',
    excerpt: 'Au bureau, avec un jean, ou sur une robe : la pièce la plus polyvalente du vestiaire.',
    body: "Avec un pantalon assorti, c'est un costume sans rigidité. Avec un jean brut et des baskets blanches, c'est la tenue de télétravail qui tient en visio. Sur une robe en maille, il structure la silhouette pour le soir.",
    productIds: ['a06', 'a07', 'a16', 'z11'],
    status: 'PUBLISHED',
    publishedDaysAgo: 21,
  },
  {
    id: 'i04',
    title: 'La maille sans effet volume',
    excerpt: 'Côtes fines, cardigans courts et longueurs maîtrisées.',
    body: "Une maille épaisse ajoute du volume ; pour l'éviter, jouez sur la finesse des côtes et sur la longueur. Un pull qui s'arrête aux hanches, rentré à l'avant dans une jupe longue, allonge la silhouette.",
    productIds: ['u02', 'a05', 'u15', 'z13'],
    status: 'PUBLISHED',
    publishedDaysAgo: 28,
  },
  {
    id: 'i05',
    title: 'Les tons sourds de décembre',
    excerpt: 'Bordeaux, kaki et sable : trois couleurs pour réchauffer un vestiaire neutre.',
    body: "Les tons sourds se combinent sans effort entre eux. Choisissez une couleur dominante par tenue, puis répétez-la une seule fois dans un accessoire.",
    productIds: ['u02', 'a20', 'z13'],
    status: 'DRAFT',
    publishedDaysAgo: null,
  },
];
