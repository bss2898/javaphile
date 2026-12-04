#include<stdio.h>
#include<stdlib.h>

struct node{
	int val;
	struct node *next;
};

struct node *insert1(struct node *head);
struct node *insertBegin(struct node *head);
struct node *insertEnd(struct node *head);
struct node *insertPos(struct node *head);
struct node *deletenode(struct node *head);
struct node *reverse(struct node *head);
void traverse(struct node *head);
int lengthC(struct node *head);
int main(){
	int ch;
	struct node *head=NULL;
	while(1){
		printf("Enter choice\n1.Insert\n2.Delete\n3.Traverse\n4.Lenght\n5.Shift Last node to first\n6.Exit\n");
		scanf("%d",&ch);
		switch(ch){
			case 1:head=insert1(head);
			       break;
			case 2:head=deletenode(head);
			       break;
			case 3:traverse(head);
			       break;
			case 4:printf("Length of linked list using recursion:%d",lengthC(head));;
				   break;	
			case 5:if(head!=NULL)head=reverse(head);
				   break;
			case 6:exit(0);
			default:exit(0);
		}
	}
	
	return 0;
}
int lengthC(struct node *temp){
	if(temp==NULL)
	return -1;
	if(temp->next==NULL)
	return 1;
	return 1+lengthC(temp->next);
}
struct node *insert1(struct node *head){
	int ch;
	printf("\n1.Insert at begin\n2.Insert at end\n3.Insert at nth position\n");
	scanf("%d",&ch);
	if(ch==1)
		head=insertBegin(head);
	else if(ch==2)
		head=insertEnd(head);
	else
		head=insertPos(head);
	return head;
}
struct node *reverse(struct node *head){
	if(head==NULL||head->next==NULL)
		return head;
	struct node *temp=head;
	struct node *prev=NULL;
	while(temp->next!=NULL){
		prev=temp;
		temp=temp->next;
	}
	prev->next=NULL;
	temp->next=head;
	head=temp;
	return head;
}
struct node *insertBegin(struct node *head){
	int data;
	printf("\nEnter data:");
	scanf("%d",&data);
	struct node *nod=(struct node *)malloc(sizeof(struct node));
	nod->val=data;
	nod->next=head;
	head=nod;
	return head;
}

struct node *insertEnd(struct node *head){
	struct node *nod=(struct node *)malloc(sizeof(struct node));
	int data;
	printf("\nEnter data:");
	scanf("%d",&data);
	nod->val=data;
	nod->next=NULL;
	if(head==NULL){
		head=nod;
		return head;
	}
	struct node *temp=head;
	while(temp->next!=NULL){
		temp=temp->next;
	}
	temp->next=nod;
	return head;
}

struct node *insertPos(struct node *head){
	struct node *nod=(struct node *)malloc(sizeof(struct node));
	int data,pos,c=1;
	printf("\nEnter data:");
	scanf("%d",&data);
	nod->val=data;
	if(head==NULL){
		nod->next=NULL;
		head=nod;
		return head;
	}
	printf("Enter position to insert:");
	scanf("%d",&pos);
	struct node *temp=head;
	while(temp->next!=NULL&&c<pos-1){
		temp=temp->next;
		c++;
	}
	nod->next=temp->next;
	temp->next=nod;
	return head;
}

struct node *deletenode(struct node *head){
	if(head==NULL)
		return head;
	int pos,c=1;
	printf("Enter position to delete:");
	scanf("%d",&pos);
	if(pos==1){
		struct node *temp=head;
		head=head->next;
		free(temp);
		return head;
	}
	struct node *temp=head;
	while(temp->next!=NULL&&c<pos-1){
		temp=temp->next;
		c++;
	}
	if(temp->next!=NULL){
		struct node *del=temp->next;
		temp->next=del->next;
		free(del);
	}
	return head;
}

void traverse(struct node *head){
	struct node *temp=head;
	while(temp!=NULL){
		printf("%d->",temp->val);
		temp=temp->next;
	}
	printf("\n");
}
